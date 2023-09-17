package ru.namibios.la2_farm_statistic;

import ru.namibios.la2_farm_statistic.dto.Loot;

import java.util.ArrayList;

public class LootExporter extends CsvExporter<Loot> {

    @Override
    public String[] headers() {
        return new String[]{"Location", "Exp", "Adena", "L-coin"};
    }

    @Override
    public String map(Loot item) {
        return item.getLocation() + DELIMETER +
                item.getExp() + DELIMETER +
                item.getAdena() + DELIMETER +
                item.getLCoin() +
                LINE;
    }

    public static void main(String[] args) {
        LootExporter lootExporter = new LootExporter();
        ArrayList<Loot> list = new ArrayList<>();
        list.add(new Loot("1", 1L,1L,1L));
        list.add(new Loot("2", 2L,2L,2L));
        list.add(new Loot("3", 3L,3L,4L));

        String export = lootExporter.export(list);

        System.out.println(export);
    }
}
