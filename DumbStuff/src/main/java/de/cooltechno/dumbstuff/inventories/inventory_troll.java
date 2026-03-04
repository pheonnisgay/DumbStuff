package de.cooltechno.dumbstuff.inventories;

import de.cooltechno.dumbstuff.util.ItemAPI;
import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;

public class inventory_troll {

    public Inventory CreateTrollInv(Player player, Player target){
        Inventory inventory = Bukkit.createInventory(target, 27, "Troll");
        inventory.setItem(8,new ItemAPI(Material.PLAYER_HEAD).setName("§6Open Demoscreen").build());
        inventory.setItem(0,new ItemAPI(Material.SADDLE).setName("test").build());

        return inventory;
    }

}
