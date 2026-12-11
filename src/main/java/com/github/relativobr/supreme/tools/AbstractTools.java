package com.github.relativobr.supreme.tools;

import static com.github.relativobr.supreme.Supreme.getSupremeOptions;

import com.github.relativobr.supreme.Supreme;
import com.github.relativobr.supreme.machine.multiblock.MultiBlockGearFabricator;
import com.github.relativobr.supreme.util.EnchantsAndEffectsUtil;
import com.github.relativobr.supreme.util.ItemGroups;
import com.github.relativobr.supreme.util.ItemTier;
import io.github.thebusybiscuit.slimefun4.api.items.SlimefunItem;
import io.github.thebusybiscuit.slimefun4.api.items.SlimefunItemStack;
import io.github.thebusybiscuit.slimefun4.core.attributes.NotPlaceable;
import io.github.thebusybiscuit.slimefun4.core.attributes.Soulbound;
import javax.annotation.Nonnull;
import javax.annotation.ParametersAreNonnullByDefault;
import org.bukkit.inventory.ItemStack;

public class AbstractTools extends SlimefunItem implements NotPlaceable {

  @ParametersAreNonnullByDefault
  private AbstractTools(@Nonnull SlimefunItemStack stack, ItemStack[] recipe) {
    super(ItemGroups.TOOLS_CATEGORY, stack, MultiBlockGearFabricator.getMachine(), recipe);
  }

  /** whether the items of this class are soulbound, set from "supreme-soulbound.tools" in config.yml */
  private static boolean soulbound = true;

  /** the item, as a soulbound one when the config asks for it */
  private static AbstractTools make(SlimefunItemStack stack, ItemStack[] recipe) {
    return soulbound ? new Bound(stack, recipe) : new AbstractTools(stack, recipe);
  }

  private static final class Bound extends AbstractTools implements Soulbound {
    private Bound(SlimefunItemStack stack, ItemStack[] recipe) {
      super(stack, recipe);
    }
  }

  public static void setup(Supreme sup) {

    soulbound = sup.getConfig().getBoolean("supreme-soulbound.tools", true);

    // add Enchant
    EnchantsAndEffectsUtil.addGearBasicEnchants(soulbound, ToolsBasic.TITANIUM_PICKAXE, ToolsBasic.AURUM_PICKAXE, ToolsBasic.ADAMANTIUM_PICKAXE,
        ToolsBasic.TITANIUM_AXE, ToolsBasic.AURUM_AXE, ToolsBasic.ADAMANTIUM_AXE, ToolsBasic.TITANIUM_SHOVEL,
        ToolsBasic.AURUM_SHOVEL, ToolsBasic.ADAMANTIUM_SHOVEL);

    // add Enchant
    EnchantsAndEffectsUtil.addGearThorniumEnchants(soulbound, ToolsThornium.THORNIUM_AXE, ToolsThornium.THORNIUM_AXE_MAGIC,
        ToolsThornium.THORNIUM_AXE_RARE, ToolsThornium.THORNIUM_AXE_EPIC, ToolsThornium.THORNIUM_AXE_LEGENDARY,
        ToolsThornium.THORNIUM_AXE_SUPREME, ToolsThornium.THORNIUM_PICKAXE, ToolsThornium.THORNIUM_PICKAXE_MAGIC,
        ToolsThornium.THORNIUM_PICKAXE_RARE, ToolsThornium.THORNIUM_PICKAXE_EPIC,
        ToolsThornium.THORNIUM_PICKAXE_LEGENDARY, ToolsThornium.THORNIUM_PICKAXE_SUPREME, ToolsThornium.THORNIUM_SHOVEL,
        ToolsThornium.THORNIUM_SHOVEL_MAGIC, ToolsThornium.THORNIUM_SHOVEL_RARE, ToolsThornium.THORNIUM_SHOVEL_EPIC,
        ToolsThornium.THORNIUM_SHOVEL_LEGENDARY, ToolsThornium.THORNIUM_SHOVEL_SUPREME);

    final AbstractTools titaniumAxe = make(ToolsBasic.TITANIUM_AXE, ToolsBasic.RECIPE_TITANIUM_AXE);
    titaniumAxe.register(sup);
    final AbstractTools aurumAxe = make(ToolsBasic.AURUM_AXE, ToolsBasic.RECIPE_AURUM_AXE);
    aurumAxe.register(sup);
    final AbstractTools adamantiumAxe = make(ToolsBasic.ADAMANTIUM_AXE, ToolsBasic.RECIPE_ADAMANTIUM_AXE);
    adamantiumAxe.register(sup);
    final AbstractTools axe = make(ToolsThornium.THORNIUM_AXE, ToolsThornium.RECIPE_THORNIUM_AXE);
    axe.register(sup);
    final AbstractTools axeMagic = make(ToolsThornium.THORNIUM_AXE_MAGIC,
        ItemTier.getMagicRecipe(ToolsThornium.THORNIUM_AXE));
    axeMagic.register(sup);
    final AbstractTools axeRare = make(ToolsThornium.THORNIUM_AXE_RARE,
        ItemTier.getRareRecipe(ToolsThornium.THORNIUM_AXE_MAGIC));
    axeRare.register(sup);
    final AbstractTools axeEpic = make(ToolsThornium.THORNIUM_AXE_EPIC,
        ItemTier.getEpicRecipe(ToolsThornium.THORNIUM_AXE_RARE));
    axeEpic.register(sup);
    final AbstractTools axeLegendary = make(ToolsThornium.THORNIUM_AXE_LEGENDARY,
        ItemTier.getLegendaryRecipe(ToolsThornium.THORNIUM_AXE_EPIC));
    axeLegendary.register(sup);
    final AbstractTools axeSupreme = make(ToolsThornium.THORNIUM_AXE_SUPREME,
        ItemTier.getSupremeRecipe(ToolsThornium.THORNIUM_AXE_LEGENDARY));
    axeSupreme.register(sup);

    final AbstractTools titaniumPickaxe = make(ToolsBasic.TITANIUM_PICKAXE,
        ToolsBasic.RECIPE_TITANIUM_PICKAXE);
    titaniumPickaxe.register(sup);
    final AbstractTools aurumPickaxe = make(ToolsBasic.AURUM_PICKAXE, ToolsBasic.RECIPE_AURUM_PICKAXE);
    aurumPickaxe.register(sup);
    final AbstractTools adamantiumPickaxe = make(ToolsBasic.ADAMANTIUM_PICKAXE,
        ToolsBasic.RECIPE_ADAMANTIUM_PICKAXE);
    adamantiumPickaxe.register(sup);
    final AbstractTools pickaxe = make(ToolsThornium.THORNIUM_PICKAXE,
        ToolsThornium.RECIPE_THORNIUM_PICKAXE);
    pickaxe.register(sup);
    final AbstractTools pickaxeMagic = make(ToolsThornium.THORNIUM_PICKAXE_MAGIC,
        ItemTier.getMagicRecipe(ToolsThornium.THORNIUM_PICKAXE));
    pickaxeMagic.register(sup);
    final AbstractTools pickaxeRare = make(ToolsThornium.THORNIUM_PICKAXE_RARE,
        ItemTier.getRareRecipe(ToolsThornium.THORNIUM_PICKAXE_MAGIC));
    pickaxeRare.register(sup);
    final AbstractTools pickaxeEpic = make(ToolsThornium.THORNIUM_PICKAXE_EPIC,
        ItemTier.getEpicRecipe(ToolsThornium.THORNIUM_PICKAXE_RARE));
    pickaxeEpic.register(sup);
    final AbstractTools pickaxeLegendary = make(ToolsThornium.THORNIUM_PICKAXE_LEGENDARY,
        ItemTier.getLegendaryRecipe(ToolsThornium.THORNIUM_PICKAXE_EPIC));
    pickaxeLegendary.register(sup);
    final AbstractTools pickaxeSupreme = make(ToolsThornium.THORNIUM_PICKAXE_SUPREME,
        ItemTier.getSupremeRecipe(ToolsThornium.THORNIUM_PICKAXE_LEGENDARY));
    pickaxeSupreme.register(sup);

    final AbstractTools titaniumShovel = make(ToolsBasic.TITANIUM_SHOVEL,
        ToolsBasic.RECIPE_TITANIUM_SHOVEL);
    titaniumShovel.register(sup);
    final AbstractTools aurumShovel = make(ToolsBasic.AURUM_SHOVEL, ToolsBasic.RECIPE_AURUM_SHOVEL);
    aurumShovel.register(sup);
    final AbstractTools adamantiumShovel = make(ToolsBasic.ADAMANTIUM_SHOVEL,
        ToolsBasic.RECIPE_ADAMANTIUM_SHOVEL);
    adamantiumShovel.register(sup);
    final AbstractTools shovel = make(ToolsThornium.THORNIUM_SHOVEL, ToolsThornium.RECIPE_THORNIUM_SHOVEL);
    shovel.register(sup);
    final AbstractTools shovelMagic = make(ToolsThornium.THORNIUM_SHOVEL_MAGIC,
        ItemTier.getMagicRecipe(ToolsThornium.THORNIUM_SHOVEL));
    shovelMagic.register(sup);
    final AbstractTools shovelRare = make(ToolsThornium.THORNIUM_SHOVEL_RARE,
        ItemTier.getRareRecipe(ToolsThornium.THORNIUM_SHOVEL_MAGIC));
    shovelRare.register(sup);
    final AbstractTools shovelEpic = make(ToolsThornium.THORNIUM_SHOVEL_EPIC,
        ItemTier.getEpicRecipe(ToolsThornium.THORNIUM_SHOVEL_RARE));
    shovelEpic.register(sup);
    final AbstractTools shovelLegendary = make(ToolsThornium.THORNIUM_SHOVEL_LEGENDARY,
        ItemTier.getLegendaryRecipe(ToolsThornium.THORNIUM_SHOVEL_EPIC));
    shovelLegendary.register(sup);
    final AbstractTools shovelSupreme = make(ToolsThornium.THORNIUM_SHOVEL_SUPREME,
        ItemTier.getSupremeRecipe(ToolsThornium.THORNIUM_SHOVEL_LEGENDARY));
    shovelSupreme.register(sup);

    // fishing rod set
    EnchantsAndEffectsUtil.addGearBasicEnchants(soulbound, ToolsBasic.TITANIUM_FISHING_ROD, ToolsBasic.AURUM_FISHING_ROD,
        ToolsBasic.ADAMANTIUM_FISHING_ROD);
    EnchantsAndEffectsUtil.addGearThorniumEnchants(soulbound, ToolsThornium.THORNIUM_FISHING_ROD,
        ToolsThornium.THORNIUM_FISHING_ROD_MAGIC, ToolsThornium.THORNIUM_FISHING_ROD_RARE,
        ToolsThornium.THORNIUM_FISHING_ROD_EPIC, ToolsThornium.THORNIUM_FISHING_ROD_LEGENDARY,
        ToolsThornium.THORNIUM_FISHING_ROD_SUPREME);

    make(ToolsBasic.TITANIUM_FISHING_ROD, ToolsBasic.RECIPE_TITANIUM_FISHING_ROD).register(sup);
    make(ToolsBasic.AURUM_FISHING_ROD, ToolsBasic.RECIPE_AURUM_FISHING_ROD).register(sup);
    make(ToolsBasic.ADAMANTIUM_FISHING_ROD, ToolsBasic.RECIPE_ADAMANTIUM_FISHING_ROD).register(sup);
    make(ToolsThornium.THORNIUM_FISHING_ROD, ToolsThornium.RECIPE_THORNIUM_FISHING_ROD).register(sup);
    make(ToolsThornium.THORNIUM_FISHING_ROD_MAGIC, ItemTier.getMagicRecipe(ToolsThornium.THORNIUM_FISHING_ROD)).register(sup);
    make(ToolsThornium.THORNIUM_FISHING_ROD_RARE, ItemTier.getRareRecipe(ToolsThornium.THORNIUM_FISHING_ROD_MAGIC)).register(sup);
    make(ToolsThornium.THORNIUM_FISHING_ROD_EPIC, ItemTier.getEpicRecipe(ToolsThornium.THORNIUM_FISHING_ROD_RARE)).register(sup);
    make(ToolsThornium.THORNIUM_FISHING_ROD_LEGENDARY, ItemTier.getLegendaryRecipe(ToolsThornium.THORNIUM_FISHING_ROD_EPIC)).register(sup);
    make(ToolsThornium.THORNIUM_FISHING_ROD_SUPREME, ItemTier.getSupremeRecipe(ToolsThornium.THORNIUM_FISHING_ROD_LEGENDARY)).register(sup);

    if (getSupremeOptions().isEnableTech()) {
      MobCollectorTools.setup(sup);
    }
  }
}
