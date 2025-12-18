package edu.mce.pachaiyappan.MobileShop.utils;

import edu.mce.pachaiyappan.MobileShop.models.Mobile;

import java.util.function.Predicate;

public class PriceFilter implements Predicate<Mobile>{
    private Double price;
    public PriceFliter(Double price){
        this.price= price;
    }
    @Override
    public boolean test(Mobile mobile) {
        return mobile.getPrice() > price;
    }
}
