package com.study;

import java.util.Arrays;

public class Inventory {
    public ItemSelf[] itemSelves;
    public Inventory(int itemCount){
        this.itemSelves = new ItemSelf[itemCount];
        initializeItemSelves();
    }
    private void initializeItemSelves(){
        int itemCode = 101;
        for(int i = 0; i < this.itemSelves.length; i++){
            ItemSelf itemSelf = new ItemSelf();
            itemSelf.codeNumber = itemCode;
            itemSelf.isSoldOut = true;
            this.itemSelves[i] = itemSelf;
            itemCode++;
        }
    }

    public void addItem(Item item, int code) throws Exception {
        ItemSelf itemSelfTray = Arrays.stream(itemSelves).filter(itemSelf -> itemSelf.codeNumber == code).findFirst().orElseThrow(() -> new Exception("Invalid code number"));
        itemSelfTray.item = item;
        itemSelfTray.isSoldOut = false;
    }
}
