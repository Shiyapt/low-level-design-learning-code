Problem Statement: Real-Time Stock Price Tracker & Alert System

Overview
Design a low-level system for a stock market brokerage app (like Groww or Zerodha) where users and automated dashboards can track real-time stock price updates. Whenever a stock's price changes, all interested listeners should be notified automatically without tight coupling between the stock data and the notification channels.

===================================================================================
Functional Requirements
Manage Subscriptions:

Users or systems should be able to subscribe (attach) and unsubscribe (detach) from specific stocks (e.g., AAPL, TCS, RELIANCE).

Price Updates:

A stock object maintains its current price (double price) and stock symbol (String symbol).

Provide a setPrice(double newPrice) method. Only notify observers when the price actually changes (i.e., newPrice != currentPrice).

Multiple Observer Types:
Support at least three different observers reacting to price changes:

MobileAppObserver: Displays a push notification banner with the stock symbol and updated price.

EmailAlertObserver: Sends an email alert, only if the price crosses a user-defined threshold (e.g., notify only when price >= targetPrice).

LoggerObserver: Logs every price change to the console/audit trail with a timestamp.

Dynamic Management:

Observers must be able to subscribe or unsubscribe at runtime without modifying the Stock class.

===================================================================================
Non-Functional / Design Requirements

Follow the Open/Closed Principle: Adding a new observer type (e.g., SmsAlertObserver or TradingBotObserver) should not require changing the Stock class.

Use interfaces (StockObservable / Subject and PriceObserver / Observer) so components stay loosely coupled.

Bonus (Thread Safety & Edge Cases):

Handle concurrent subscribe/unsubscribe calls safely during notification.

Prevent duplicate subscriptions of the same observer to the same stock.

Sample Flow to Test in Main.java
Create a stock: TCS with initial price 3800.0.

Create observers:

A mobile app display for User A.

An email alert for User B set to trigger only when TCS >= 4000.0.

A system logger.

Subscribe all three to TCS.

Call tcs.setPrice(3850.0) → Mobile app and Logger react; Email alert stays silent.

Call tcs.setPrice(3850.0) again → Nobody is notified (price didn't change).

Call tcs.setPrice(4050.0) → All three react!

Unsubscribe the Logger, then call tcs.setPrice(4100.0) → Only Mobile app and Email alert react.