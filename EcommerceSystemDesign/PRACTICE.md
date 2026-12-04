# E-commerce LLD practice roadmap

Each step practises one SOLID principle or design pattern. Build it yourself first, then
answer the "Interviewer asks" question out loud, as if you were in the interview.

## How to run

From the `MyArena` folder:

```sh
javac -d out $(find EcommerceSystemDesign -name '*.java')
java -cp out EcommerceSystemDesign.Main
```

## Already done

- [x] `Product`: validation, `getId()`, `equals()`/`hashCode()` by id
- [x] `ShoppingCart`: quantities through `CartItem`; adding the same product again merges lines
- [x] `CartPriceCalculator`: pricing is kept out of the cart (**SRP**)
- [x] `Party` / `PartyRole`: public constructors, `PartyStatus` enum instead of a String

## Roadmap

### 1. Inventory stock + `InventoryReporter` (SRP)
- [ ] `Inventory`: stock per product id, with `addStock`, `reserve(productId, qty)` and `release(productId, qty)`
- [ ] `InventoryReporter`: `lowStockReport(threshold)`. It only reads stock and never changes it.
- **Interviewer asks:** "Two customers buy the last unit at the same moment. What happens?"
  (Look up `synchronized`, `ConcurrentHashMap.compute`, `ReentrantLock`.)

### 2. Discounts (Open/Closed + Strategy pattern)
- [ ] `interface DiscountStrategy { double apply(double subtotal, ShoppingCart cart); }`
- [ ] `PercentageDiscount`, `FlatDiscount`, `BuyXGetYFree`
- [ ] `CartPriceCalculator.calculateTotal(cart, List<DiscountStrategy>)`
- **Interviewer asks:** "Add a new festival discount. Which existing files change?" (Answer: none. You only add a new class.)

### 3. Payment (Interface Segregation + Strategy)
- [ ] `PaymentMethod { PaymentResult pay(double amount); }`
- [ ] A separate `Refundable { void refund(String paymentId); }`
- [ ] `CardPayment` and `UpiPayment` implement both. `CashOnDelivery` implements only `PaymentMethod`.
- **Interviewer asks:** "Why not put `refund()` in `PaymentMethod`?"

### 4. Order + checkout (State pattern)
- [ ] `OrderItem`: productId, name, **priceAtPurchase**, quantity. Copy the price in; don't keep a reference to `Product`.
- [ ] `OrderHeader`: id, party, items, total, status, createdAt
- [ ] `OrderStatus`: CREATED → PAID → SHIPPED → DELIVERED. CANCELLED is allowed only before SHIPPED, and any invalid transition throws.
- [ ] `CheckoutService`: reserve stock → price → pay → create order → clear cart. If payment fails, release the stock.
- **Interviewer asks:** "Why does `OrderItem` store the price instead of the `Product`?"

### 5. Shipment (Liskov Substitution + Factory)
- [ ] Turn `ShipmentMethod` into an interface with `double cost(OrderHeader order)` and `int estimatedDays()`
- [ ] `StandardShipping`, `ExpressShipping`, `StorePickup`. Every one must honour the contract, with no `UnsupportedOperationException`.
- [ ] `ShipmentMethodFactory.create(ShipmentType type)`
- **Interviewer asks:** "Is a `DigitalDelivery` that throws in `estimatedDays()` acceptable?"

### 6. Repositories (Dependency Inversion)
- [ ] `interface OrderRepository { save, findById, findByParty }` and `InMemoryOrderRepository`
- [ ] `CheckoutService` receives `OrderRepository`, `Inventory` and `PaymentMethod` through its constructor and never calls `new` on them
- **Interviewer asks:** "How would you unit-test `CheckoutService` without a real database?"

### 7. Notifications (Observer pattern)
- [ ] `interface OrderEventListener { void onStatusChange(OrderHeader order); }`
- [ ] `EmailNotifier` and `SmsNotifier` get notified whenever an order's status changes

### 8. Users and permissions (fill the empty `Security` package)
- [ ] Replace the single `Party → PermissionType` link with `Party → List<PartyRole> → PermissionGroup → Set<Permission>`
- [ ] Make `Permission` an enum: `VIEW_PRODUCT`, `PLACE_ORDER`, `MANAGE_INVENTORY`, ...
- [ ] `party.hasPermission(Permission p)`

### 9. Polish
- [ ] Switch money from `double` to `BigDecimal`. **Interviewer asks:** "Why is `double` wrong for money?" (Try `0.1 + 0.2`.)
- [ ] Move `ShoppingCart`, `CartItem` and `CartPriceCalculator` into a `Cart` package. Inventory is about stock, not shopping.
- [ ] Add JUnit tests for edge cases: empty cart, negative quantity, cancelling a shipped order

## How to answer an LLD question in about 45 minutes

1. **Clarify (5 min).** Ask questions, then write down what is in scope and what is out.
2. **Entities.** Nouns become classes, verbs become methods.
3. **Relationships.** Decide is-a or has-a. Prefer composition over inheritance.
4. **Code.** Interfaces and enums first, then the core classes and the 2–3 key methods.
5. **Walk through.** Trace one use case end to end, then cover edge cases and concurrency.
6. **Extend.** Expect "now add X". Show that it means a new class, not edits to old ones.

## Classic questions to practise next (one folder each in `MyArena`)

| Problem | What it tests |
|---|---|
| Amazon Locker | Picking the smallest locker that fits (Strategy), pickup codes, expiry |
| Unix `find` / file search | Filters by size, extension and name, combined with AND/OR (OCP, Specification/Composite) |
| Parking Lot | Spot and vehicle types, fee calculation (Strategy, Factory) |
| Vending Machine | State pattern |
| Elevator System | State, plus a scheduling Strategy |
| LRU Cache | HashMap + doubly linked list, thread safety |
| Movie Ticket Booking | Concurrent seat locking |
| Logger / Rate Limiter | Singleton, Chain of Responsibility, rate-limiting algorithm as a Strategy |
