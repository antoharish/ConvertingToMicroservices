# Payment Service Setup Guide

## Issue: 500 Internal Server Error

The payment service requires a valid Stripe API key to process payments. The current configuration uses a placeholder key which will cause failures.

## Root Cause

The error `[500] during [POST] to [http://payment-service/api/payments/create]` occurs because:

1. **Missing `quantity` field** - Fixed ✅ (Now added to PaymentRequest DTO)
2. **Invalid Stripe API Key** - The service is configured with a placeholder key: `sk_test_your_stripe_secret_key_here`

## Solutions

### Option 1: Use a Real Stripe Test Key (Recommended for Testing)

1. **Get a Stripe Test Key:**
   - Sign up at https://stripe.com (free)
   - Go to Developers → API Keys
   - Copy your **Test Secret Key** (starts with `sk_test_`)

2. **Update `application.yml`:**
   ```yaml
   stripe:
     secretKey: sk_test_YOUR_ACTUAL_STRIPE_KEY_HERE
   ```

3. **Restart payment-service**

### Option 2: Mock Payment Service (For Development Without Stripe)

If you don't want to use Stripe for testing, you can modify the payment service to return a mock response. However, this requires code changes.

## Current Fixes Applied

✅ **Added `quantity` field** to `PaymentRequest` DTO in booking-service
✅ **Updated all booking services** to include `quantity` when creating payment requests
✅ **Added better error handling** in payment service for missing Stripe key
✅ **Added validation** in payment controller for required fields

## Testing After Fix

1. **Update Stripe Key** in `microservices/payment-service/src/main/resources/application.yml`
2. **Restart payment-service**
3. **Try booking again:**
   ```http
   POST http://localhost:8080/hotelBookings?userId=1&email=john.doe@example.com&hotelId=1&bookingDate=2025-12-20&quantity=2
   ```

## Expected Behavior

### With Valid Stripe Key:
- Payment session created successfully
- Returns `PaymentResponse` with `sessionId` and `sessionUrl`
- Payment record saved in database

### With Invalid/Missing Stripe Key:
- Returns clear error: "Stripe secret key is not configured"
- No payment record created

## Stripe Test Mode

When using Stripe test keys:
- Use test card numbers: `4242 4242 4242 4242`
- Any future expiry date
- Any 3-digit CVC
- Any ZIP code

## Important Notes

- **Stripe keys are environment-specific**: Test keys only work in test mode
- **Never commit real Stripe keys** to version control
- **Use environment variables** for production:
  ```yaml
  stripe:
    secretKey: ${STRIPE_SECRET_KEY}
  ```

## Error Messages

| Error | Cause | Solution |
|-------|-------|----------|
| "Stripe secret key is not configured" | Missing/invalid key | Add valid Stripe key to application.yml |
| "Invalid payment type" | Wrong enum value | Use: HOTEL, FLIGHT, or ITINERARY |
| "User ID is required" | Missing userId | Include userId in request |
| "Booking ID is required" | Missing bookingId | Include bookingId in request |

