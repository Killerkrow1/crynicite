package net.killerkrow.crynicite.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricAdvancementProvider;
import net.killerkrow.crynicite.Crynicite;
import net.killerkrow.crynicite.init.ModBlocks;
import net.killerkrow.crynicite.init.ModItems;
import net.minecraft.advancement.Advancement;
import net.minecraft.advancement.AdvancementFrame;
import net.minecraft.advancement.criterion.InventoryChangedCriterion;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

import java.util.function.Consumer;

public class ModAdvancementProvider extends FabricAdvancementProvider {
    public ModAdvancementProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateAdvancement(Consumer<Advancement> consumer) {
        Advancement rootAdvancement = Advancement.Builder.create()
                .display(
                        ModItems.CRYNICITE_INGOT, // Display icon
                        Text.translatable("advancement.crynicite.root.title"), // Title
                        Text.translatable("advancement.crynicite.root.desc"),  // Description
                        new Identifier("minecraft", "textures/gui/advancements/backgrounds/adventure.png"),
                        AdvancementFrame.TASK, // TASK, GOAL, or CHALLENGE
                        true,  // Show toast popup
                        true,  // Announce in chat
                        false  // Hidden until completed
                )
                .criterion("has_first_item", InventoryChangedCriterion.Conditions.items(ModItems.CRYNICITE_INGOT))
                .build(consumer, Crynicite.MOD_ID + "/root");

        Advancement scissorblades = Advancement.Builder.create()
                .parent(rootAdvancement)
                .display(
                        ModItems.CRYNICITE_SCISSORBLADES,
                        Text.translatable("advancement.crynicite.second.title"),
                        Text.translatable("advancement.crynicite.second.desc"),
                        null,
                        AdvancementFrame.GOAL,
                        true,
                        true,
                        false
                )
                .criterion("has_second_item", InventoryChangedCriterion.Conditions.items(ModItems.CRYNICITE_SCISSORBLADES))
                .build(consumer, Crynicite.MOD_ID + "/get_second_item");

        Advancement oblitusblock = Advancement.Builder.create()
                .parent(rootAdvancement)
                .display(
                        ModBlocks.OBLITUS_BLOCK,
                        Text.translatable("advancement.crynicite.third.title"),
                        Text.translatable("advancement.crynicite.third.desc"),
                        null,
                        AdvancementFrame.GOAL,
                        true,
                        true,
                        false
                )
                .criterion("has_third_item", InventoryChangedCriterion.Conditions.items(ModBlocks.OBLITUS_BLOCK))
                .build(consumer, Crynicite.MOD_ID + "/get_third_item");

        Advancement smokebomb = Advancement.Builder.create()
                .parent(rootAdvancement)
                .display(
                        ModItems.PYRITE_SMOKE_BOMB,
                        Text.translatable("advancement.crynicite.fourth.title"),
                        Text.translatable("advancement.crynicite.fourth.desc"),
                        null,
                        AdvancementFrame.GOAL,
                        true,
                        true,
                        false
                )
                .criterion("has_fourth_item", InventoryChangedCriterion.Conditions.items(ModItems.PYRITE_SMOKE_BOMB))
                .build(consumer, Crynicite.MOD_ID + "/get_fourth_item");

        Advancement eversor = Advancement.Builder.create()
                .parent(rootAdvancement)
                .display(
                        ModItems.TEST_ITEM,
                        Text.translatable("advancement.crynicite.fifth.title"),
                        Text.translatable("advancement.crynicite.fifth.desc"),
                        null,
                        AdvancementFrame.GOAL,
                        true,
                        true,
                        false
                )
                .criterion("has_fifth_item", InventoryChangedCriterion.Conditions.items(ModItems.TEST_ITEM))
                .build(consumer, Crynicite.MOD_ID + "/get_fifth_item");

        Advancement oblitusarmor = Advancement.Builder.create()
                .parent(rootAdvancement)
                .display(
                        ModItems.OBLITUS_CHESTPLATE,
                        Text.translatable("advancement.crynicite.full_armor.title"),
                        Text.translatable("advancement.crynicite.full_armor.description"),
                        null,
                        AdvancementFrame.CHALLENGE,
                        true,
                        true,
                        false
                )
                .criterion("has_helmet", InventoryChangedCriterion.Conditions.items(ModItems.OBLITUS_HELMET))
                .criterion("has_chestplate", InventoryChangedCriterion.Conditions.items(ModItems.OBLITUS_CHESTPLATE))
                .criterion("has_leggings", InventoryChangedCriterion.Conditions.items(ModItems.OBLITUS_LEGGINGS))
                .criterion("has_boots", InventoryChangedCriterion.Conditions.items(ModItems.OBLITUS_BOOTS))
                .build(consumer, "crynicite:full_armor");
    }
}