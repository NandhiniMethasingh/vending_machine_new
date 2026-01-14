-- cart total is not get updated harcoded as zero 
items.stream()
     .map(CartItem::getTotalAmount)  // ← always 0
     .reduce(BigDecimal.ZERO, BigDecimal::add);


quantity is not getting updated for the same item in Cartservice.java -- fixes
3