package de.cooltechno.dumbstuff.CustomRecipes;

import de.cooltechno.dumbstuff.Main;
import de.cooltechno.dumbstuff.util.ItemAPI;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.ShapedRecipe;

public class recipe_spring {

    ItemStack Spring = new ItemAPI(Material.FEATHER).setName("§gDJump").setLore("You will get propelled on right click").build();

    public void Initialize(){
        ShapedRecipe SpringRecipe = new ShapedRecipe(new NamespacedKey(Main.plugin,"spring"), Spring);
        SpringRecipe.shape("FFF","FRF","FFF");
        SpringRecipe.setIngredient('F',Material.FEATHER);
        SpringRecipe.setIngredient('R',Material.BLAZE_ROD);

        Bukkit.addRecipe(SpringRecipe);
    }


}
