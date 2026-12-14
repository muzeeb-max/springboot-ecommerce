function increaseCount(button) {
    // 1. Find the specific product card that contains the clicked button
    const card = button.closest(".cart-card");
    
    // 2. Find the counter span inside THAT specific card
    const counterSpan = card.querySelector(".counter");
    const priceSpan = card.querySelector(".price");
    // 3. Read the current number, add 1, and update the display
    let unitPrice = parseFloat(priceSpan.dataset.price);
    let currentCount = parseInt(counterSpan.textContent, 10);
    let currentprice = parseInt(priceSpan.textContent, 10);
    currentprice += unitPrice;
    currentCount++;
    counterSpan.textContent = currentCount;
    priceSpan.textContent = currentprice;
}
function decreaseCount(button) {
    // 1. Find the specific product card that contains the clicked button
    const card = button.closest(".cart-card");
    
    // 2. Find the counter span inside THAT specific card
    const counterSpan = card.querySelector(".counter");
    const priceSpan = card.querySelector(".price")

    
    // 3. Read the current number, add 1, and update the display
    const unitPrice = parseFloat(priceSpan.dataset.price);
    let currentCount = parseInt(counterSpan.textContent, 10);
    let currentprice = parseInt(priceSpan.textContent,10);
    currentprice = currentprice-unitPrice;
    currentCount--;
    if(currentCount == 0){
        const productId = card.dataset.id;

        fetch("/cart/" + productId, {
            method: "DELETE"
        })
        .then(() => {
            card.remove();
        });
        const heading = document.querySelector(".empty");
        heading.textContent = "Your Cart is Empty 😔";
        return;
    }
    counterSpan.textContent = currentCount;
    priceSpan.textContent = currentprice;
}