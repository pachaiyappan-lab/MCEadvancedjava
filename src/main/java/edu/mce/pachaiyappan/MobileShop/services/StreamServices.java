package edu.mce.pachaiyappan.MobileShop.services;

import edu.mce.pachaiyappan.MobileShop.models.Mobile;
import edu.mce.pachaiyappan.MobileShop.repositories.MobileRepository;

import java.util.List;
import java.util.Scanner;

public class StreamServices {
    private MobileRepository repo;
    private Scanner Scan;
    private List<Mobile>mobile;

    public StreamServices(){
        repo = new MobileRepository();
        Scan = new Scanner(System.in);
        mobile = repo.readMobiles();

    }
public void showallMobiles(){
        for (int index = 0; index< mobile.size();index++)

        System.out.println(mobile.get(index));
    }
    public void fliterMobilesByBrand(){
        String brand;
        System.out.println("Enter Brand to Fliter:");
        brand=scan.nextLine();
        Mobiles.stream()
                .filter((mobile) -> mobile.getPrice() > price)
                .forEach(System.out::println);

    }
}
