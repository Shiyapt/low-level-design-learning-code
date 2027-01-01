Problem Statement 2: Dynamic Fare Calculation Engine (Ride-Sharing App)
1. Context
You are building the fare estimation module for a ride-sharing app (like Uber or Ola). A user requests a ride from point A to point B, and the app needs to calculate the fare based on the pricing strategy active for that ride (Normal, Surge/Peak Hours, or Ride-Pass Discount).

Currently, the RideService has a giant if-else block calculating different formulas. Adding a new promo or pricing rule means editing RideService directly.
=================================================================================

2. Objective
Design and implement a modular Fare Calculation Engine using the Strategy Design Pattern where pricing algorithms can be swapped at runtime without modifying RideService.
=================================================================================

3. Functional Requirements
Input Context (RideDetails): Create a model/data class holding the trip info so you aren't passing 4–5 loose parameters around:

distanceKm (double)

durationMinutes (double)

baseFare (double)

Pricing Strategies (Implement at least 3):

Standard Pricing: baseFare + (distanceKm * perKmRate) + (durationMinutes * perMinRate)

Surge Pricing: Same as standard, multiplied by a surgeMultiplier (e.g., 1.5x or 2.0x—must be > 1.0).

Subscription / Discount Pricing: Applies a flat percentage discount (e.g., 20% off) with a maximum discount cap (e.g., max ₹100 off).

Output Contract (FareEstimate): Instead of returning a raw double or using System.out.println inside strategies, return a result object containing:

strategyName (String)

finalAmount (double)

breakdown (String message explaining the calculation)

Extensibility: Adding a Night Charge Pricing strategy later must require only one new class—zero edits to RideService.

===================================================================================
4. Design Constraints (Focus on These!)
No if-else chains in RideService to pick or run pricing math.

No half-built objects: Make sure RideService either requires a PricingStrategy in its constructor or accepts one directly in calculateFare(RideDetails details, PricingStrategy strategy).

Centralize shared validation: Check that distanceKm > 0, durationMinutes > 0, and baseFare >= 0 once inside RideService—don't repeat those checks in every strategy.

Encapsulation: Keep all fields private (and final where they shouldn't change).

Clean separation: Keep all System.out.println calls strictly inside Client / Main.java, not inside the strategies or service.

==============================================================================
5. Expected Test Scenarios in Main.java
Estimate a 10 km, 25 min ride using Standard Pricing.

Switch to Surge Pricing (1.8x) on the same RideDetails and compare the estimate.

Switch to Discount Pricing (20% off, capped at ₹100) on a short ride (under cap) and a long ride (hits the ₹100 cap).

Pass an invalid RideDetails (e.g., distanceKm = -5) and verify RideService rejects it cleanly before calling any strategy.