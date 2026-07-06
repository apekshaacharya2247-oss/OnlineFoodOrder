<!DOCTYPE html>
<html>
<head>
    <title>Checkout - Payment</title>
    <link rel="stylesheet" href="css/checkout.css">
</head>

<body>

<div class="checkout-box">

    <h1>Secure Checkout</h1>
    <p>Complete your order</p>

    <form action="CheckoutServlet" method="post">

        <label>Delivery Address</label>
        <textarea name="address" placeholder="Enter full address" required></textarea>

        <label>Payment Method</label>
        <div class="payment-options">
            <label><input type="radio" name="paymentMode" value="COD" checked> Cash on Delivery</label>
            <label><input type="radio" name="paymentMode" value="UPI"> UPI</label>
            <label><input type="radio" name="paymentMode" value="CARD"> Card</label>
        </div>

        <button type="submit">Place Order</button>

    </form>

</div>

</body>
</html>