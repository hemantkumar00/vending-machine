package com.study;

import com.study.stateDesignPattern.IdleState;
import com.study.stateDesignPattern.MachineState;

import java.util.ArrayList;
import java.util.List;

public class VendingMachine {
    public Inventory inventory;
    public MachineState state;
    public List<Coin> coins;
    public ItemSelf currentItem;
    public VendingMachine(){
        this.state = new IdleState();
        this.coins = new ArrayList<>();
        this.inventory = new Inventory(10);
        this.currentItem = null;
    }
}
