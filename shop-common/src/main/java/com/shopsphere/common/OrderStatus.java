package com.shopsphere.common;

public enum OrderStatus {
    DELIVERED(),
    CANCELLED(),
    SHIPPED(DELIVERED),
    PAID(SHIPPED, CANCELLED),
    NEW(PAID, CANCELLED);

    private final OrderStatus[] allowedNext;

    OrderStatus(OrderStatus... allowedNext) {
        this.allowedNext = allowedNext;
    }

    public boolean canMoveTo(OrderStatus next) {
        // TODO: loop over allowedNext, return true if next is found
		for(OrderStatus os : allowedNext) {
			if(os == next) {
				return true;
			}
            
		}return false;		
    }
}