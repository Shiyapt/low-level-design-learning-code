Problem Statement: Modular Payment Gateway System

=================================================================
1. Context
You are building the payment checkout module for an e-commerce platform. Currently, the checkout service uses a large if-else block to handle different payment methods (Credit Card, UPI, and Wallet). Every time the business adds a new payment method, developers have to modify the core CheckoutService class—violating the Open/Closed Principle and risking bugs in existing payment flows.

===================================================================
2. Objective
Design and implement a modular, extensible Payment Gateway System in Java using the Strategy Design Pattern so that new payment methods can be added or swapped at runtime without modifying the core checkout logic.


===================================================================
3. Functional Requirements
Multiple Payment Methods: Support at least three payment strategies out of the box:

Credit/Debit Card (requires card number, expiry, CVV).

UPI (requires a UPI ID / VPA like name@upi).

Digital Wallet (requires a wallet ID / phone number and sufficient balance).

Runtime Selection: A user must be able to choose—and even switch—their payment method dynamically during checkout.

Payment Validation & Processing:

Each payment strategy must perform its own basic validation before processing (e.g., UPI ID contains @, card number has 16 digits, wallet has enough balance).

Return a clear payment result/receipt (PaymentResult or status with a transaction ID, amount, status SUCCESS / FAILED, and a message).

Extensibility: Adding a fourth payment method later (e.g., NetBanking or Cash on Delivery) must require only creating a new class—zero changes to PaymentService / CheckoutService.


=================================================================================
4. Non-Functional Requirements & Design Constraints
No if-else / switch chains inside the PaymentService context class for executing payments.

Encapsulation: Keep payment-method-specific fields (like CVV or UPI ID) inside their respective strategy classes, not dumped into one giant PaymentRequest class full of unused null fields.

=================================================================================
5. Bonus Challenges (Once the basic version works)
Combine with Factory Pattern: Add a PaymentStrategyFactory so the client doesn't directly instantiate concrete strategy classes.

Add a New Method: Implement NetBankingStrategy without touching PaymentService.java.

Retry / Fallback Strategy: If a primary payment method fails (e.g., insufficient wallet balance), allow the user to retry the same order with a different strategy.

Processing Fees: Add a calculateFee(double amount) method to the strategy interface (e.g., 2% fee for Credit Card, 0% for UPI).

==================================================================================
6. Expected Test Scenarios in Main.java
Paying ₹1,500 via UPI with a valid ID (SUCCESS).

Paying ₹1,500 via UPI with an invalid ID (FAILED validation).

Paying ₹5,000 via Credit Card (SUCCESS).

Switching the strategy on the same PaymentService instance to Wallet and attempting a payment that exceeds the wallet balance (FAILED).