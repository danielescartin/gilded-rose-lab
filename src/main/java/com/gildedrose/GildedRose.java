package com.gildedrose;

class GildedRose {

    private final String AGED_BRIE = "Aged Brie";
    private final String PASS = "Backstage passes to a TAFKAL80ETC concert";
    private final String SULFURAS = "Sulfuras, Hand of Ragnaros";


    Item[] items;

    public GildedRose(Item[] items) {
        this.items = items;
    }

    public void updateQuality() {
        for (Item item : items) {
            if (item.quality >= 0 && item.quality <= 50) {
                switch (item.name) {
                    case AGED_BRIE:
                        if (item.sellIn <= 0) {
                            decreaseQuality(item, -2);
                        } else {
                            decreaseQuality(item, -1);
                        }
                        break;
                    case PASS:
                        if (item.sellIn <= 0) {
                            item.quality = 0;
                        } else if (item.sellIn < 6) {
                            decreaseQuality(item, -3);
                        } else if (item.sellIn < 11) {
                            decreaseQuality(item, -2);
                        } else {
                            decreaseQuality(item, -1);
                        }
                        break;
                    case SULFURAS:
                        break;
                    default:
                        if (item.sellIn <= 0) {
                            decreaseQuality(item, 2);
                        } else {
                            decreaseQuality(item, 1);
                        }
                        break;
                }

                item.sellIn--;
            }

//            if (!item.name.equals("Aged Brie") && !item.name.equals("Backstage passes to a TAFKAL80ETC concert")) {
//                if (item.quality > 0) {
//                    if (!item.name.equals("Sulfuras, Hand of Ragnaros")) {
//                        item.quality = item.quality - 1;
//                    }
//                }
//            } else {
//                if (item.quality < 50) {
//                    item.quality = item.quality + 1;
//
//                    if (item.name.equals("Backstage passes to a TAFKAL80ETC concert")) {
//                        if (item.sellIn < 11) {
//                            if (item.quality < 50) {
//                                item.quality = item.quality + 1;
//                            }
//                        }
//
//                        if (item.sellIn < 6) {
//                            if (item.quality < 50) {
//                                item.quality = item.quality + 1;
//                            }
//                        }
//                    }
//                }
//            }
//
//            if (!item.name.equals("Sulfuras, Hand of Ragnaros")) {
//                item.sellIn = item.sellIn - 1;
//            }
//
//            if (item.sellIn < 0) {
//                if (!item.name.equals("Aged Brie")) {
//                    if (!item.name.equals("Backstage passes to a TAFKAL80ETC concert")) {
//                        if (item.quality > 0) {
//                            if (!item.name.equals("Sulfuras, Hand of Ragnaros")) {
//                                item.quality = item.quality - 1;
//                            }
//                        }
//                    } else {
//                        item.quality = 0;
//                    }
//                } else {
//                    if (item.quality < 50) {
//                        item.quality = item.quality + 1;
//                    }
//                }
//            }
        }
    }

    private void decreaseQuality(Item item, int qualityLoss) {
        item.quality -= qualityLoss;
        if (item.quality < 0) {
            item.quality = 0;
        } else if (item.quality > 50) {
            item.quality = 50;
        }
    }
}
