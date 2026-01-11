package com.blockrealm.lobby.model;

import org.bukkit.Material;

public enum Achievement {

    FIRST_JOIN("Primeiros Passos", "Entre no servidor pela primeira vez.", Material.LEATHER_BOOTS, 100),
    ADD_FRIEND("Social", "Adicione um amigo.", Material.BOOK, 200),
    CREATE_PARTY("Líder Nato", "Crie sua primeira party.", Material.NETHER_STAR, 300),
    FIND_SECRET("Explorador", "Encontre o easter egg no spawn.", Material.COMPASS, 500),
    JOIN_CLAN("Família", "Entre em um clan.", Material.BANNER, 300),

    
    SW_FIRST_WIN("SkyWars: Primeira Vitória", "Vença uma partida de SkyWars.", Material.DIAMOND_SWORD, 500),
    SW_KILLER("SkyWars: Assassino", "Mate 10 jogadores no SkyWars.", Material.IRON_SWORD, 200),
    SW_SNIPER("SkyWars: Sniper", "Acerte uma flechada a 30 blocos.", Material.BOW, 400),
    SW_VOID("SkyWars: Adeus", "Derrube um jogador no void.", Material.FEATHER, 150),
    SW_LUCKY("SkyWars: Sortudo", "Encontre um item lendário nos baús.", Material.GOLD_INGOT, 300),
    SW_MASTER("SkyWars: Mestre", "Vença 10 partidas de SkyWars.", Material.DIAMOND_BLOCK, 1000),

    
    BW_BED_BREAKER("BedWars: Destruidor", "Destrua uma cama no BedWars.", Material.BED, 300),
    BW_FIRST_WIN("BedWars: Conquistador", "Vença uma partida de BedWars.", Material.EMERALD, 500),
    BW_FINAL_KILL("BedWars: Exterminador", "Faça uma Final Kill.", Material.SKULL_ITEM, 300),
    BW_SHOPPER("BedWars: Consumista", "Compre todos os upgrades de time.", Material.GOLD_NUGGET, 400),
    BW_DEFENDER("BedWars: Protetor", "Fique na base defendendo por 5 minutos.", Material.OBSIDIAN, 200),
    BW_LEGEND("BedWars: Lenda", "Vença 10 partidas de BedWars.", Material.EMERALD_BLOCK, 1000),

    
    PG_WINNER("Party Games: Festeiro", "Vença um minigame no Party Games.", Material.CAKE, 250),
    PG_TRIPLE("Party Games: Triple Kill", "Vença 3 minigames seguidos.", Material.FIREWORK, 500),
    PG_PARTICIPANT("Party Games: Participante", "Jogue 10 partidas completas.", Material.PAPER, 300),
    PG_ARTIST("Party Games: Artista", "Vença o minigame de Pixel Art.", Material.WOOL, 200),
    PG_PARKOUR("Party Games: Ninja", "Complete o Parkour sem cair.", Material.LEATHER_BOOTS, 400),
    PG_LUCK("Party Games: Sorte de Principiante", "Vença seu primeiro minigame.", Material.RABBIT_FOOT, 150),

    
    GW_EXPLORER("Galaxy Wars: Explorador", "Visite 5 planetas diferentes.", Material.COMPASS, 300),
    GW_CONQUEROR("Galaxy Wars: Conquistador", "Domine um planeta inimigo.", Material.BEACON, 600),
    GW_PILOT("Galaxy Wars: Piloto", "Voe com uma nave pela primeira vez.", Material.FEATHER, 200),
    GW_ALIEN("Galaxy Wars: Invasor", "Mate 5 alienígenas.", Material.SLIME_BALL, 250),
    GW_COMMANDER("Galaxy Wars: Comandante", "Lidere sua equipe para a vitória.", Material.NETHER_STAR, 800),
    GW_VETERAN("Galaxy Wars: Veterano", "Jogue 20 horas de Galaxy Wars.", Material.WATCH, 1500),

    
    LOBBY_PARKOUR("Parkour Master", "Complete o parkour do lobby.", Material.GOLD_BOOTS, 500),
    SECRET_CAVE("Caverna Secreta", "Encontre a caverna secreta.", Material.COAL_ORE, 300),
    VILLAGER_TALK("Negociador", "Fale com todos os NPCs do lobby.", Material.EMERALD, 400),
    TOP_RANK("Top Rank", "Alcance o topo do ranking de coins.", Material.GOLD_BLOCK, 2000),
    FRIENDLY("Amigável", "Tenha 10 amigos na lista.", Material.BOOK_AND_QUILL, 500);

    private final String name;
    private final String description;
    private final Material icon;
    private final int reward;

    Achievement(String name, String description, Material icon, int reward) {
        this.name = name;
        this.description = description;
        this.icon = icon;
        this.reward = reward;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public Material getIcon() {
        return icon;
    }

    public int getReward() {
        return reward;
    }
}
