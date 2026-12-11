package com.niveavisual.client.cosmetics;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.util.*;

public class CosmeticsManager {
    private final Map<String, CosmeticItem> registry = new LinkedHashMap<>();
    private final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    public CosmeticsManager() {
        register(new CosmeticItem("cryo_wings", "Cryo Dragon Wings", CosmeticItem.Slot.BACK, CosmeticItem.Rarity.MYTHIC));
        register(new CosmeticItem("cyber_halo", "Nivea Cyber Halo", CosmeticItem.Slot.HEAD, CosmeticItem.Rarity.EPIC));
        register(new CosmeticItem("frost_crown", "Glacier Crown", CosmeticItem.Slot.HEAD, CosmeticItem.Rarity.MYTHIC));
        register(new CosmeticItem("nivea_cape", "Nivea Gradient Cape", CosmeticItem.Slot.BACK, CosmeticItem.Rarity.RARE));
    }

    public void register(CosmeticItem item) {
        registry.put(item.getId(), item);
    }

    public List<CosmeticItem> getEquipped() {
        return registry.values().stream().filter(CosmeticItem::isEquipped).toList();
    }

    public String exportPresetJson() {
        return gson.toJson(registry.values());
    }
}
