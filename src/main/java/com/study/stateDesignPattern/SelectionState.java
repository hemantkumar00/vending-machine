package com.study.stateDesignPattern;

import com.study.Coin;
import com.study.Item;
import com.study.ItemSelf;
import com.study.VendingMachine;

import java.util.Arrays;
import java.util.List;

public class SelectionState implements MachineState {
    @Override
    public void clickOnInsertCoinButton(VendingMachine vendingMachine) throws Exception {
        throw new Exception("Already clicked on insert coin button");
    }

    @Override
    public void clickOnStartProductSelectionButton(VendingMachine vendingMachine) throws Exception {
        throw new Exception("Already clicked on start product selection button");
    }

    @Override
    public void insertCoin(VendingMachine vendingMachine, Coin coin) throws Exception {
        throw new Exception("Now you can not insert coin");
    }

    @Override
    public void chooseProduct(VendingMachine vendingMachine, int codeNumber) throws Exception {
        if (Arrays.stream(vendingMachine.inventory.itemSelves).anyMatch(itemSelf -> itemSelf.codeNumber == codeNumber)) {
            ItemSelf item = Arrays.stream(vendingMachine.inventory.itemSelves).filter(itemSelf -> itemSelf.codeNumber == codeNumber).findFirst().get();
            int amount = item.item.price;
            int paidAmount = vendingMachine.coins.stream().mapToInt(coin -> coin.value).sum();
            if(paidAmount < amount) {
                refundFullMoney(vendingMachine);
                return;
            }
            vendingMachine.currentItem = item;
            vendingMachine.state = new DispenseState();
        } else {
            throw new Exception("Invalid code number");
        }
    }

    @Override
    public int getChange(int returnChangeMoney) throws Exception {
        throw new Exception("You can not choose machine will give automatically");
    }

    @Override
    public Item dispenseProduct(VendingMachine vendingMachine, int codeNumber) throws Exception {
        throw new Exception("Select some product at lease so can be dispensed");
    }

    @Override
    public List<Coin> refundFullMoney(VendingMachine vendingMachine) throws Exception {
        List<Coin> coins = vendingMachine.coins;
        vendingMachine.coins = List.of();
        vendingMachine.state = new IdleState();
        vendingMachine.currentItem = null;
        return coins;
    }
}
