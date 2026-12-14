function addToCart(id) {

    console.log("Clicked ID:", id);
    
    fetch("/cart", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify({
            productId: id
        })
    });
    alert("Added to cart Sucessfully! ")
}