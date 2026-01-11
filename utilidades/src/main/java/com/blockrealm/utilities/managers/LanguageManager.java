package com.blockrealm.utilities.managers;

import com.blockrealm.utilities.UtilitiesPlugin;
import org.bukkit.entity.Player;
import java.util.HashMap;
import java.util.Map;

public class LanguageManager {

    private final Map<String, Map<String, String>> languages = new HashMap<>();
    private final UtilitiesPlugin plugin;

    public LanguageManager(UtilitiesPlugin plugin) {
        this.plugin = plugin;
        loadLanguages();
    }

    private void loadLanguages() {
        
        Map<String, String> pt = new HashMap<>();

        
        pt.put("msg.no_permission", "&6&lBlockly &8» &cVocê não tem permissão para utilizar este comando.");
        pt.put("msg.command.unknown", "&6&lBlockly &8» &cOops! Este comando não existe.");
        pt.put("msg.only_players", "&cApenas jogadores.");

        
        pt.put("msg.vanish.enabled", "&6&lBlockly &8» &aVocê entrou no modo Vanish.");
        pt.put("msg.vanish.disabled", "&6&lBlockly &8» &cVocê saiu do modo Vanish.");
        pt.put("msg.vanish.log.enabled", "&7[LOG] %player% entrou no modo Vanish.");
        pt.put("msg.vanish.log.disabled", "&7[LOG] %player% saiu do modo Vanish.");

        
        pt.put("msg.cmd.tp.usage", "&6&lBlockly &8» &cUse: /tp <jogador> [alvo]");
        pt.put("msg.cmd.tp.not_found", "&6&lBlockly &8» &cNão consegui encontrar o jogador %player%.");
        pt.put("msg.cmd.tp.success", "&6&lBlockly &8» &eLevei você até &f%target%&e!");
        pt.put("msg.cmd.tp.not_found_one", "&6&lBlockly &8» &cOps! Não encontrei um dos jogadores.");
        pt.put("msg.cmd.tp.success_other", "&6&lBlockly &8» &eTeleportei &f%player% &epara &f%target%&e.");
        pt.put("msg.cmd.tp.notify_other", "&6&lBlockly &8» &eFui solicitada para levar você até &f%target%&e!");

        
        pt.put("msg.cmd.tell.no_reply", "&6&lBlockly &8» &cNinguém falou com você recentemente.");
        pt.put("msg.cmd.tell.usage.r", "&6&lBlockly &8» &cUse: /r <mensagem>");
        pt.put("msg.cmd.tell.offline", "&6&lBlockly &8» &cO jogador parece estar offline agora.");
        pt.put("msg.cmd.tell.usage", "&6&lBlockly &8» &cUse: /tell <jogador> <mensagem>");
        pt.put("msg.cmd.tell.self", "&6&lBlockly &8» &cEi! Você não pode conversar consigo mesmo!");
        pt.put("msg.cmd.tell.format.to", "&7(Para &f%target%&7): &7%msg%");
        pt.put("msg.cmd.tell.format.from", "&7(De &f%sender%&7): &7%msg%");

        
        pt.put("msg.cmd.group.usage", "&6&lBlockly &8» &eOps! Tente usar: &f/group set &eou &f/group list");
        pt.put("msg.cmd.group.list.header", "&6&lBlockly &8» &eConfira os grupos disponíveis:");
        pt.put("msg.cmd.group.usage.set", "&6&lBlockly &8» &eOps! Tente usar: &f/group set <player> <group>");
        pt.put("msg.cmd.group.unknown",
                "&6&lBlockly &8» &cNão conheço esse grupo. Que tal olhar a lista em &f/group list&c?");
        pt.put("msg.cmd.group.self_set", "&6&lBlockly &8» &cVocê não pode alterar seu próprio grupo.");
        pt.put("msg.cmd.group.superior", "&6&lBlockly &8» &cVocê não pode definir um grupo superior ou igual ao seu.");
        pt.put("msg.cmd.group.not_found", "&6&lBlockly &8» &cNão consegui encontrar esse jogador online.");
        pt.put("msg.cmd.group.target_superior",
                "&6&lBlockly &8» &cVocê não pode alterar o cargo de alguém superior a você.");
        pt.put("msg.cmd.group.already", "&6&lBlockly &8» &eOops! Este jogador já possui esse cargo.");
        pt.put("msg.cmd.group.success",
                "&6&lBlockly &8» &eProntinho! Atualizei o grupo de &f%target% &epara %group%&e.");
        pt.put("msg.cmd.group.notify", "&6&lBlockly &8» &eOba! Seu grupo foi atualizado para %group%&e. Aproveite!");
        pt.put("msg.cmd.group.vanish_reset", "&cVocê saiu do modo Vanish pois seu cargo foi alterado.");

        
        pt.put("msg.cmd.clan.usage.accept", "&6&lBlockly &8» &cUso: /clan aceitar <nome>");
        pt.put("msg.cmd.clan.usage.deny", "&6&lBlockly &8» &cUso: /clan negar <nome>");
        pt.put("msg.cmd.clan.unknown", "&6&lBlockly &8» &cComando desconhecido.");

        
        pt.put("msg.cmd.friend.usage", "&6&lBlockly &8» &eUse: /amigos {adicionar, remover, pedidos, lista} {nick}");
        pt.put("msg.cmd.friend.usage.add", "&6&lBlockly &8» &eUse: /amigos adicionar <jogador>");
        pt.put("msg.cmd.friend.self", "&6&lBlockly &8» &cVocê não pode se adicionar.");
        pt.put("msg.cmd.friend.not_found", "&6&lBlockly &8» &cJogador inexistente ou nunca entrou no servidor.");
        pt.put("msg.cmd.friend.already", "&6&lBlockly &8» &cVocês já são amigos!");
        pt.put("msg.cmd.friend.pending", "&6&lBlockly &8» &cVocê já enviou um pedido para este jogador.");
        pt.put("msg.cmd.friend.sent", "&6&lBlockly &8» &aPedido de amizade enviado para &e%target%&a!");
        pt.put("msg.cmd.friend.received", "&6&lBlockly &8» &e%sender% &aenviou um pedido de amizade! ");
        pt.put("msg.cmd.friend.accept_btn", "[ACEITAR] ");
        pt.put("msg.cmd.friend.hover.accept", "Clique para aceitar");
        pt.put("msg.cmd.friend.deny_btn", "[NEGAR]");
        pt.put("msg.cmd.friend.hover.deny", "Clique para negar");
        pt.put("msg.cmd.friend.usage.accept", "&6&lBlockly &8» &eUse: /amigos aceitar <jogador>");
        pt.put("msg.cmd.friend.not_found_online", "&6&lBlockly &8» &cJogador não encontrado online.");
        pt.put("msg.cmd.friend.no_request", "&6&lBlockly &8» &cVocê não tem um pedido desse jogador.");
        pt.put("msg.cmd.friend.accepted", "&6&lBlockly &8» &aVocê aceitou o pedido de amizade de &e%target%&a!");
        pt.put("msg.cmd.friend.accepted_target", "&6&lBlockly &8» &e%player% &aaceitou seu pedido de amizade!");
        pt.put("msg.cmd.friend.usage.deny", "&6&lBlockly &8» &eUse: /amigos negar <jogador>");
        pt.put("msg.cmd.friend.denied", "&6&lBlockly &8» &cVocê negou o pedido de amizade de &e%target%&c.");
        pt.put("msg.cmd.friend.denied_target", "&6&lBlockly &8» &e%player% &cnegou seu pedido de amizade.");
        pt.put("msg.cmd.friend.usage.remove", "&6&lBlockly &8» &eUse: /amigos remover <jogador>");
        pt.put("msg.cmd.friend.not_friends", "&6&lBlockly &8» &cVocês não são amigos.");
        pt.put("msg.cmd.friend.removed", "&6&lBlockly &8» &cVocê removeu &e%target% &cdos seus amigos.");
        pt.put("msg.cmd.friend.help", "&6&lBlockly &8» &eComandos: adicionar, aceitar, remover, lista");
        pt.put("msg.friends.online", "&6&lBlockly &8» &eEncontrei &b%count% &e%label% online: &f%names%");
        pt.put("msg.friends.requests", "&6&lBlockly &8» &eVocê tem &b%count% &epedidos de amizade pendentes. ");
        pt.put("msg.friends.requests.view", "[VISUALIZAR]");
        pt.put("msg.friends.requests.hover", "Clique para ver os pedidos.");

        
        pt.put("msg.cmd.pc.usage", "&6&lBlockly &8» &eUse: &f/pc <mensagem>");
        pt.put("msg.cmd.party.usage", "&6&lBlockly &8» &eUse: &f/party {convidar, aceitar, negar} ...");
        pt.put("msg.cmd.party.usage.invite", "&6&lBlockly &8» &eUse: &f/party convidar <nick>");
        pt.put("msg.cmd.party.not_found", "&6&lBlockly &8» &cJogador não encontrado.");
        pt.put("msg.cmd.party.usage.accept", "&6&lBlockly &8» &eUse: &f/party aceitar <nick>");
        pt.put("msg.cmd.party.usage.deny", "&6&lBlockly &8» &eUse: &f/party negar <nick>");
        pt.put("msg.cmd.party.unknown", "&6&lBlockly &8» &eComando desconhecido.");

        
        pt.put("scoreboard.title", "&6&lBLOCK REALM");
        pt.put("scoreboard.rank", "&fCargo: ");
        pt.put("scoreboard.coins", "&fCoins: &e");
        pt.put("scoreboard.lobby", "&fLobby: &a#1");
        pt.put("scoreboard.players", "&fJogadores: &b");

        
        pt.put("lore.click_play", "&eClique esquerdapara jogar!");
        pt.put("lore.right_click_favorite", "&eClique direito para favoritar!");
        pt.put("lore.click_view", "&eClique para visualizar.");
        pt.put("lore.click_select", "&eClique para selecionar.");
        pt.put("lore.selected", "&aSelecionado!");
        pt.put("lore.click_toggle", "&eClique para alternar.");
        pt.put("lore.click_mine", "&eClique para minerar dados.");
        pt.put("lore.click_consult", "&eClique para consultar.");
        pt.put("lore.click_start", "&eClique para iniciar.");
        pt.put("lore.click_link", "&eClique para ver o link.");
        pt.put("lore.click_play_action", "&eClique para jogar.");
        pt.put("lore.click_remove", "&eClique para remover.");
        pt.put("word.active", "&aAtivado");
        pt.put("word.disabled", "&cDesativado");
        pt.put("word.member", "&7Membro");
        pt.put("item.back.name", "&cVoltar");
        pt.put("item.back.to_profile.lore", "&7Voltar ao menu principal.");
        pt.put("item.back.to_battlepass.lore", "&7Voltar ao Battle Pass.");
        pt.put("item.barrier.none.name", "&cNenhum favorito");

        
        pt.put("game.skywars.name", "&eSkyWars");
        pt.put("game.skywars.lore1", "&7Batalhe nas ilhas flutuantes!");
        pt.put("game.skywars.lore2", "&7Solo e Dupla.");
        pt.put("game.bedwars.name", "&cBedWars");
        pt.put("game.bedwars.lore1", "&7Proteja sua cama e");
        pt.put("game.bedwars.lore2", "&7destrua a dos inimigos!");
        pt.put("game.partygames.name", "&dParty Games");
        pt.put("game.partygames.lore1", "&7Mini-jogos rápidos e");
        pt.put("game.partygames.lore2", "&7divertidos com amigos!");
        pt.put("game.galaxywars.name", "&bGalaxy Wars");
        pt.put("game.galaxywars.lore1", "&7Guerra espacial com");
        pt.put("game.galaxywars.lore2", "&7armas a laser e");
        pt.put("game.galaxywars.lore3", "&7sabre de luz!");

        
        pt.put("menu.selector.title", "Seletor de Jogos");
        pt.put("menu.profile.title", "Meu Perfil");
        pt.put("menu.favorites.title", "Favoritos");
        pt.put("menu.cosmetics.title", "Cosméticos");
        pt.put("menu.battlepass.title", "Battle Pass");
        pt.put("menu.rewards.title", "Recompensas BP");
        pt.put("menu.preferences.title", "Preferências");
        pt.put("menu.language.title", "Idioma");
        pt.put("menu.blockly.title", "Blockly AI");
        pt.put("menu.friend.list.title", "Amigos");
        pt.put("menu.friend.requests.title", "Pedidos de Amizade");
        pt.put("menu.friend.manage.prefix", "Gerenciar: ");
        pt.put("menu.party.system.title", "Sistema de Party");
        pt.put("menu.party.public.title", "Parties Públicas");
        pt.put("menu.party.manage.title", "Gerenciar Party");
        pt.put("menu.party.members.title", "Membros da Party");
        pt.put("menu.party.custom.title", "Partida Personalizada");
        pt.put("menu.clan.system.title", "Sistema de Clan");
        pt.put("menu.clan.manage.title", "Gerenciar Clan");
        pt.put("menu.clan.members.title", "Membros do Clan");
        pt.put("menu.cosmetics.hats.title", "Chapéus");
        pt.put("menu.cosmetics.clothes.title", "Roupas");
        pt.put("menu.cosmetics.capes.title", "Capas");
        pt.put("menu.cosmetics.medals.title", "Medalhas");
        pt.put("menu.cosmetics.particles.title", "Partículas");
        pt.put("menu.cosmetics.emotes.title", "Emotes");
        pt.put("menu.cosmetics.gadgets.title", "Gadgets");
        pt.put("menu.cosmetics.pets.title", "Pets");
        pt.put("menu.cosmetics.mounts.title", "Montarias");
        pt.put("menu.cosmetics.morphs.title", "Morphs");
        pt.put("menu.cosmetics.miniatures.title", "Miniaturas");
        pt.put("menu.cosmetics.companions.title", "Companheiros");
        pt.put("msg.cosmetics.selected", "&6&lBlockly &8» &fVocê selecionou: &a%item%");

        
        pt.put("item.profile.head.name", "&aInformações do Jogador");
        pt.put("item.profile.stats.rank", "&7Cargo: %rank%");
        pt.put("item.profile.stats.lastlogin", "&7Último Login: &f%date%");
        pt.put("item.profile.stats.firstlogin", "&7Primeiro Login: &f%date%");

        pt.put("item.social.friends.name", "&bAmigos");
        pt.put("item.social.friends.lore", "&7Gerencie sua lista de amigos.");
        pt.put("item.social.party.name", "&dParty");
        pt.put("item.social.party.lore", "&7Jogue com seus amigos.");
        pt.put("item.social.clan.name", "&6Clan");
        pt.put("item.social.clan.lore", "&7Gerencie seu clan.");
        pt.put("item.social.achievements.name", "&eConquistas");
        pt.put("item.social.achievements.lore", "&7Veja suas conquistas.");

        pt.put("item.stats.battlepass.name", "&6Battle Pass");
        pt.put("item.stats.battlepass.lore", "&7Veja seu progresso e recompensas.");
        pt.put("item.settings.preferences.name", "&cPreferências");
        pt.put("item.settings.preferences.lore", "&7Configure sua experiência.");
        pt.put("item.settings.language.name", "&eIdioma");
        pt.put("item.language.pt_br.name", "&aPortuguês (Brasil)");
        pt.put("item.language.en_us.name", "&aEnglish (US)");
        pt.put("item.language.es_es.name", "&aEspañol");

        
        pt.put("item.prefs.tell.name", "&eMensagens Privadas");
        pt.put("item.prefs.tell.lore1", "&7Ative ou desative o");
        pt.put("item.prefs.tell.lore2", "&7recebimento de mensagens privadas.");
        pt.put("item.prefs.partyrequest.name", "&dPedidos de Party");
        pt.put("item.prefs.partyrequest.lore1", "&7Ative ou desative o");
        pt.put("item.prefs.partyrequest.lore2", "&7recebimento de pedidos de party.");
        pt.put("item.prefs.friendrequest.name", "&bPedidos de Amizade");
        pt.put("item.prefs.friendrequest.lore1", "&7Ative ou desative o");
        pt.put("item.prefs.friendrequest.lore2", "&7recebimento de pedidos de amizade.");
        pt.put("item.prefs.blood.name", "&cSangue");
        pt.put("item.prefs.blood.lore1", "&7Ative ou desative o");
        pt.put("item.prefs.blood.lore2", "&7sangue visual ao levar dano.");
        pt.put("item.prefs.autoplay.name", "&aAuto-Play");
        pt.put("item.prefs.autoplay.lore1", "&7Entrar automaticamente");
        pt.put("item.prefs.autoplay.lore2", "&7em uma nova partida.");
        pt.put("item.prefs.music.name", "&dMúsica");
        pt.put("item.prefs.music.lore1", "&7Ative ou desative a");
        pt.put("item.prefs.music.lore2", "&7música do Lobby.");

        pt.put("item.prefs.vis.all.name", "&aTodos Visíveis");
        pt.put("item.prefs.vis.all.lore", "&7Ver todos os jogadores.");
        pt.put("item.prefs.vis.friends.name", "&5Apenas Amigos");
        pt.put("item.prefs.vis.friends.lore", "&7Ver apenas amigos e staff.");
        pt.put("item.prefs.vis.none.name", "&8Ninguém Visível");
        pt.put("item.prefs.vis.none.lore", "&7Ocultar todos os jogadores.");

        
        pt.put("item.hotbar.selector.name", "&aSeletor de Jogos");
        pt.put("item.hotbar.selector.lore", "&7Clique para escolher um jogo!");
        pt.put("item.hotbar.profile.name", "&aMeu Perfil");
        pt.put("item.hotbar.profile.lore", "&7Clique para ver estatísticas e opções.");
        pt.put("item.hotbar.cosmetics.name", "&aCosméticos");
        pt.put("item.hotbar.cosmetics.lore", "&7Personalize seu visual!");
        pt.put("item.hotbar.blockly.name", "&6Blockly AI");
        pt.put("item.hotbar.blockly.lore", "&7Sua assistente inteligente.");
        pt.put("item.hotbar.blockly.lore2", "&7Clique para interagir.");
        pt.put("item.hotbar.visibility.lime.name", "&fJogadores: &aVisíveis");
        pt.put("item.hotbar.visibility.lime.lore", "&7Clique para alterar.");
        pt.put("item.hotbar.visibility.purple.name", "&fJogadores: &5Amigos");
        pt.put("item.hotbar.visibility.purple.lore", "&7Clique para alterar.");
        pt.put("item.hotbar.visibility.gray.name", "&fJogadores: &cOcultos");
        pt.put("item.hotbar.visibility.gray.lore", "&7Clique para alterar.");

        
        pt.put("lore.click_play_action", "&eClique para jogar!");
        pt.put("lore.click_remove", "&cClique para remover dos favoritos.");
        pt.put("lore.selected", "&aSelecionado!");
        pt.put("item.barrier.none.name", "&cNenhum favorito");
        pt.put("item.favorites.none.lore1", "&7Você ainda não adicionou");
        pt.put("item.favorites.none.lore2", "&7nenhum jogo aos favoritos.");
        pt.put("item.back.name", "&cVoltar");
        pt.put("item.back.to_profile.lore", "&7Voltar para o perfil.");
        pt.put("item.back.to_battlepass.lore", "&7Voltar para o Battle Pass.");

        
        pt.put("lore.status.online", "&eStatus: &aOnline");
        pt.put("lore.status.offline", "&eStatus: &cOffline");
        pt.put("lore.click_manage", "&eClique para gerenciar.");
        pt.put("item.friend.requests.name", "&ePedidos de Amizade");
        pt.put("msg.friend.requests.none", "&7Você não possui pedidos pendentes.");
        pt.put("msg.friend.requests.count", "&aVocê possui &e%count% &apedidos!");
        pt.put("lore.click_view", "&7Clique para ver.");
        pt.put("lore.left_accept", "&aClique Esquerdo: &fAceitar");
        pt.put("lore.right_deny", "&cClique Direito: &fRecusar");
        pt.put("item.friend.remove.name", "&cRemover Amigo");

        
        pt.put("item.battlepass.progress.name", "&bSeu Progresso");
        pt.put("item.battlepass.progress.lore1", "&7Nível atual:");
        pt.put("item.battlepass.progress.lore2", "&7XP:");
        pt.put("item.battlepass.progress.lore3", "&7Progresso:");
        pt.put("item.battlepass.reward.name", "&aRecompensa Nível");
        pt.put("item.battlepass.locked.lore1", "&cBloqueado!");
        pt.put("item.battlepass.locked.lore2", "&7Disponível no nível:");
        pt.put("item.battlepass.viewall.name", "&eVer Todas as Recompensas");
        pt.put("item.battlepass.viewall.lore1", "&7Clique para ver todas");
        pt.put("item.battlepass.viewall.lore2", "&7as recompensas do passe.");

        
        pt.put("msg.party.disabled_self", "&cVocê desativou os pedidos de party.");
        pt.put("msg.party.disabled", "&cEste jogador desativou os pedidos de party.");
        pt.put("msg.party.not_in_party", "&cVocê não está em uma party.");
        pt.put("msg.party.not_in_party", "&cVocê não está em uma party.");
        pt.put("msg.party.chat.format", "&dParty &8» &f%sender%: &e%msg%");

        
        pt.put("msg.clan.already_in", "&6&lBlockly &8» &cVocê já está em um clan.");
        pt.put("msg.clan.name_taken", "&6&lBlockly &8» &cJá existe um clan com este nome.");
        pt.put("msg.clan.created", "&6&lBlockly &8» &aClan %name% criado com sucesso!");
        pt.put("msg.clan.left", "&6&lBlockly &8» &eVocê saiu do clan.");
        pt.put("msg.clan.disbanded", "&6&lBlockly &8» &cO clan foi desfeito pelo líder.");
        pt.put("msg.clan.only_leader_invite", "&6&lBlockly &8» &cApenas o líder pode convidar.");
        pt.put("msg.clan.player_not_found", "&6&lBlockly &8» &cJogador não encontrado.");
        pt.put("msg.clan.target_already_in", "&6&lBlockly &8» &cEste jogador já tem um clan.");
        pt.put("msg.clan.invite.pending", "&6&lBlockly &8» &cEste jogador já tem um convite pendente.");
        pt.put("msg.clan.invite.expired_target", "&6&lBlockly &8» &eO convite para o clan %clan% expirou.");
        pt.put("msg.clan.invite.expired_sender", "&6&lBlockly &8» &eO convite de clan para %target% expirou.");
        pt.put("msg.clan.invite.sent", "&6&lBlockly &8» &aConvite enviado para %target%.");
        pt.put("msg.clan.invite.received", "&6&lBlockly &8» &eVocê foi convidado para o clan %clan%. ");
        pt.put("msg.clan.invite.none", "&6&lBlockly &8» &cVocê não tem convites pendentes.");
        pt.put("msg.clan.invite.wrong_clan", "&6&lBlockly &8» &cEste convite não é para o clan %clan%.");
        pt.put("msg.clan.not_exist", "&6&lBlockly &8» &cEste clan não existe mais.");
        pt.put("msg.clan.joined", "&6&lBlockly &8» &aVocê entrou no clan %clan%!");
        pt.put("msg.clan.member_joined", "&6&lBlockly &8» &a%player% entrou no clan.");
        pt.put("msg.clan.invite.denied", "&6&lBlockly &8» &cVocê negou o convite.");
        pt.put("msg.clan.invite.invalid", "&6&lBlockly &8» &cConvite inválido ou expirado.");

        
        pt.put("item.clan.create.name", "&aCriar Clan");
        pt.put("item.clan.create.lore", "&7Crie sua própria organização.");
        pt.put("item.clan.rankings.name", "&eRankings");
        pt.put("item.clan.rankings.lore", "&7Veja os melhores clans.\\n\\n&cEm breve...");
        pt.put("item.clan.info.name", "&bInformações: ");
        pt.put("lore.clan.leader", "&6Líder");
        pt.put("lore.clan.member", "&7Membro");
        pt.put("lore.clan.members", "&7Membros: ");
        pt.put("item.clan.members.name", "&aMembros");
        pt.put("item.clan.members.lore", "&7Gerencie ou veja os membros.");
        pt.put("item.clan.add_player.name", "&eAdicionar Jogador");
        pt.put("item.clan.add_player.lore", "&7Convide jogadores para o clan.");
        pt.put("item.clan.disband.name", "&cDesfazer Clan");
        pt.put("item.clan.disband.lore", "&7Excluir permanentemente o clan.");
        pt.put("item.clan.leave.name", "&cSair do Clan");
        pt.put("item.clan.leave.lore", "&7Sair deste clan.");
        pt.put("msg.party.already_in_party", "&6&lBlockly &8» &cVocê já está em uma party.");
        pt.put("msg.party.created", "&6&lBlockly &8» &aParty criada com sucesso!");
        pt.put("msg.party.invite.self", "&6&lBlockly &8» &cVocê não pode convidar a si mesmo.");
        pt.put("msg.party.target_already_in_party", "&6&lBlockly &8» &cEste jogador já está em uma party.");
        pt.put("msg.party.only_leader_invite", "&6&lBlockly &8» &cApenas o líder pode convidar.");
        pt.put("msg.party.invite.expired_target", "&6&lBlockly &8» &eO convite de %leader% expirou.");
        pt.put("msg.party.invite.expired_sender", "&6&lBlockly &8» &eO convite para %target% expirou.");
        pt.put("msg.party.invite.sent", "&6&lBlockly &8» &aConvite enviado para %target%.");
        pt.put("msg.party.invite.received", "&6&lBlockly &8» &e%leader% te convidou para a party. ");
        pt.put("msg.party.invite.none", "&6&lBlockly &8» &cVocê não tem convites pendentes.");
        pt.put("msg.party.leader_offline", "&6&lBlockly &8» &cO líder da party não está mais online.");
        pt.put("msg.party.disbanded_or_null", "&6&lBlockly &8» &cA party não existe mais.");
        pt.put("msg.party.joined", "&6&lBlockly &8» &aVocê entrou na party de %leader%.");
        pt.put("msg.party.member_joined", "&6&lBlockly &8» &a%player% entrou na party.");
        pt.put("msg.party.invite.denied", "&6&lBlockly &8» &cConvite negado.");
        pt.put("msg.party.invite.denied_sender", "&6&lBlockly &8» &c%player% negou o seu convite.");
        pt.put("msg.party.left", "&6&lBlockly &8» &eVocê saiu da party.");
        pt.put("msg.party.member_left", "&6&lBlockly &8» &e%player% saiu da party.");
        pt.put("msg.party.disbanded", "&6&lBlockly &8» &cA party foi desfeita.");
        pt.put("msg.party.privacy_changed", "&6&lBlockly &8» &eA party agora é %status%&e.");
        pt.put("item.party.create.name", "&aCriar Party");
        pt.put("item.party.create.lore", "&7Clique para criar sua party.");
        pt.put("item.party.search.name", "&eProcurar Party Pública");
        pt.put("item.party.search.lore", "&7Encontre jogadores para jogar.");
        pt.put("item.party.toggle.public", "Party Pública (Clique para Fechar)");
        pt.put("item.party.toggle.private", "Party Privada (Clique para Abrir)");
        pt.put("item.party.members.name", "Lista de Membros");
        pt.put("item.party.members.lore", "Veja quem está na sua party.");
        pt.put("item.party.public.name", "Party de %leader%");
        pt.put("item.party.public.unknown", "Party Desconhecida");
        pt.put("lore.party.members_count", "Membros: ");
        pt.put("lore.party.click_join", "Clique para entrar!");
        pt.put("lore.party.leader", "Líder da Party");
        pt.put("lore.party.member", "Membro");
        pt.put("lore.party.promote", "&eClique Direito para promover a Líder.");
        pt.put("lore.party.kick", "&eClique Esquerdo para remover da Party.");
        pt.put("word.unknown", "Desconhecido");
        pt.put("item.party.invite.name", "&eConvidar Jogador");
        pt.put("item.party.match.name", "&6Criar Partida Personalizada");
        pt.put("item.party.disband.name", "&cDesfazer Party");
        pt.put("item.party.leave.name", "&cSair da Party");

        
        pt.put("msg.connect", "&6&lBlockly &8» &eConectando ao servidor &f%game%&e...");
        pt.put("msg.favorite.added", "&6&lBlockly &8» &a%game% &eadicionado aos favoritos!");
        pt.put("msg.favorite.removed", "&6&lBlockly &8» &c%game% &eremovido dos favoritos.");
        pt.put("msg.visibility.all", "&6&lBlockly &8» &aAgora você pode ver todos os jogadores!");
        pt.put("msg.visibility.friends", "&6&lBlockly &8» &aAgora você vê apenas seus amigos!");
        pt.put("msg.visibility.none", "&6&lBlockly &8» &cTodos os jogadores foram ocultados!");
        pt.put("msg.visibility.cooldown", "&6&lBlockly &8» &cAguarde um pouco para mudar a visibilidade novamente.");
        pt.put("msg.language.updated", "&6&lBlockly &8» &aIdioma atualizado com sucesso!");
        pt.put("msg.welcome.line1", "&6&lBLOCK REALM &8» &eOlá, &f%player%&e! Bem-vindo ao nosso servidor.");
        pt.put("msg.welcome.line2", "&6&lBLOCK REALM &8» &eExplore nossos minijogos e divirta-se!");
        pt.put("msg.join.vip", "&8[&a+&8] %prefix%%player% &eentrou no lobby!");

        
        pt.put("item.cosmetics.hats.name", "&eChapéus");
        pt.put("item.cosmetics.hats.lore", "&7Adorne sua cabeça!");
        pt.put("item.cosmetics.clothes.name", "&bRoupas");
        pt.put("item.cosmetics.clothes.lore", "&7Vista-se com estilo!");
        pt.put("item.cosmetics.capes.name", "&dCapas");
        pt.put("item.cosmetics.capes.lore", "&7Voe com elegância!");
        pt.put("item.cosmetics.medals.name", "&6Medalhas");
        pt.put("item.cosmetics.medals.lore", "&7Exiba suas conquistas!");
        pt.put("item.cosmetics.particles.name", "&aPartículas");
        pt.put("item.cosmetics.particles.lore", "&7Brilhe por onde passar!");
        pt.put("item.cosmetics.emotes.name", "&eEmotes");
        pt.put("item.cosmetics.emotes.lore", "&7Expresse-se!");
        pt.put("item.cosmetics.gadgets.name", "&cGadgets");
        pt.put("item.cosmetics.gadgets.lore", "&7Brinquedos divertidos!");
        pt.put("item.cosmetics.pets.name", "&bPets");
        pt.put("item.cosmetics.pets.lore", "&7Adote um companheiro!");
        pt.put("item.cosmetics.mounts.name", "&6Montarias");
        pt.put("item.cosmetics.mounts.lore", "&7Viaje com estilo!");
        pt.put("item.cosmetics.morphs.name", "&dMorphs");
        pt.put("item.cosmetics.morphs.lore", "&7Transforme-se!");
        pt.put("item.cosmetics.miniatures.name", "&aMiniaturas");
        pt.put("item.cosmetics.miniatures.lore", "&7Pequenos companheiros!");
        pt.put("item.cosmetics.exclusive", "&cExclusivo para &f%rank% &cou superior.");

        
        pt.put("item.remove.name", "&cRemover Cosmético");
        pt.put("item.remove.lore", "&7Clique para remover seu cosmético atual.");
        pt.put("item.back.name", "&cVoltar");
        pt.put("item.back.lore", "&7Clique para voltar.");
        pt.put("lore.click_view", "&eClique para ver.");
        pt.put("lore.click_select", "&eClique para selecionar.");
        pt.put("lore.selected", "&aSelecionado!");
        pt.put("lore.add_favorites", "&eBotão Direito para favoritar.");

        
        pt.put("item.cosmetics.hats.ancestral_portal.name", "&6Portal Ancestral");
        pt.put("item.cosmetics.hats.ancestral_portal.lore", "&7Um portal para o passado.");
        pt.put("item.cosmetics.hats.void_sword.name", "&8Espada do Vazio");
        pt.put("item.cosmetics.hats.void_sword.lore", "&7Forjada na escuridão.");
        pt.put("item.cosmetics.hats.storm_aura.name", "&bAura de Tempestade");
        pt.put("item.cosmetics.hats.storm_aura.lore", "&7Relâmpagos ao seu redor.");
        pt.put("item.cosmetics.hats.cosmos_stars.name", "&dEstrelas do Cosmos");
        pt.put("item.cosmetics.hats.cosmos_stars.lore", "&7O brilho do universo.");
        pt.put("item.cosmetics.hats.celestial_moon.name", "&fLua Celestial");
        pt.put("item.cosmetics.hats.celestial_moon.lore", "&7A luz da noite pura.");
        pt.put("item.cosmetics.hats.final_judgment_sun.name", "&6Sol do Julgamento");
        pt.put("item.cosmetics.hats.final_judgment_sun.lore", "&7O calor final reinante.");
        pt.put("item.cosmetics.hats.eternity_diamond.name", "&bDiamante da Eternidade");
        pt.put("item.cosmetics.hats.eternity_diamond.lore", "&7Indestrutível e raro.");
        pt.put("item.cosmetics.hats.netherite_core.name", "&8Núcleo de Netherite");
        pt.put("item.cosmetics.hats.netherite_core.lore", "&7O coração do submundo.");
        pt.put("item.cosmetics.hats.destiny_statue.name", "&7Estátua do Destino");
        pt.put("item.cosmetics.hats.destiny_statue.lore", "&7O futuro em pedra.");
        pt.put("item.cosmetics.hats.jeweled_crown.name", "&eCoroa de Joias");
        pt.put("item.cosmetics.hats.jeweled_crown.lore", "&7Digna de um imperador.");
        pt.put("item.cosmetics.hats.flaming_skull.name", "&cCaveira Flamejante");
        pt.put("item.cosmetics.hats.flaming_skull.lore", "&7O fogo que nunca apaga.");
        pt.put("item.cosmetics.hats.blaze_head.name", "&eCabeça de Blaze");
        pt.put("item.cosmetics.hats.blaze_head.lore", "&7Quente ao toque.");
        pt.put("item.cosmetics.hats.enderman_head.name", "&5Cabeça de Enderman");
        pt.put("item.cosmetics.hats.enderman_head.lore", "&7Não olhe nos olhos.");
        pt.put("item.cosmetics.hats.slime_head.name", "&aCabeça de Slime");
        pt.put("item.cosmetics.hats.slime_head.lore", "&7Grudento e verde.");
        pt.put("item.cosmetics.hats.stylized_creeper.name", "&2Creeper Estilizado");
        pt.put("item.cosmetics.hats.stylized_creeper.lore", "&7Sss... boom!");
        pt.put("item.cosmetics.hats.legendary_helmet.name", "&6Capacete Lendário");
        pt.put("item.cosmetics.hats.legendary_helmet.lore", "&7Relíquia de heróis antigos.");
        pt.put("item.cosmetics.hats.futuristic_helmet.name", "&bCapacete Futurista");
        pt.put("item.cosmetics.hats.futuristic_helmet.lore", "&7Tecnologia de ponta.");
        pt.put("item.cosmetics.hats.robot_head.name", "&7Cabeça de Robô");
        pt.put("item.cosmetics.hats.robot_head.lore", "&7Bip bop boop.");
        pt.put("item.cosmetics.hats.alien_head.name", "&aCabeça de Alien");
        pt.put("item.cosmetics.hats.alien_head.lore", "&7De outro planeta.");
        pt.put("item.cosmetics.hats.demon_horns.name", "&cChifres Demoníacos");
        pt.put("item.cosmetics.hats.demon_horns.lore", "&7Poder das trevas.");
        pt.put("item.cosmetics.hats.ram_horns.name", "&fChifres de Carneiro");
        pt.put("item.cosmetics.hats.ram_horns.lore", "&7Para dar cabeçadas.");
        pt.put("item.cosmetics.hats.dark_aura.name", "&8Aura Sombria");
        pt.put("item.cosmetics.hats.dark_aura.lore", "&7Trevas em movimento.");
        pt.put("item.cosmetics.hats.ice_aura.name", "&bAura de Gelo");
        pt.put("item.cosmetics.hats.ice_aura.lore", "&7Frio congelante.");
        pt.put("item.cosmetics.hats.floating_cloud.name", "&fNuvem Flutuante");
        pt.put("item.cosmetics.hats.floating_cloud.lore", "&7Leve como o ar.");
        pt.put("item.cosmetics.hats.eye_of_ender.name", "&5Olho do Fim");
        pt.put("item.cosmetics.hats.eye_of_ender.lore", "&7Ele vê tudo.");
        pt.put("item.cosmetics.hats.floating_gold_block.name", "&eBloco de Ouro Flutuante");
        pt.put("item.cosmetics.hats.floating_gold_block.lore", "&7Ostentação máxima.");
        pt.put("item.cosmetics.hats.ender_chest.name", "&5Baú do Fim");
        pt.put("item.cosmetics.hats.ender_chest.lore", "&7Guarde seus segredos.");
        pt.put("item.cosmetics.hats.magic_book.name", "&dLivro Mágico");
        pt.put("item.cosmetics.hats.magic_book.lore", "&7Feitiços antigos.");
        
        pt.put("item.cosmetics.hats.ancestral_portal.name", "&5Portal Ancestral");
        pt.put("item.cosmetics.hats.ancestral_portal.lore", "&7Um portal para o desconhecido.");
        pt.put("item.cosmetics.hats.astronaut.name", "&fCapacete de Astronauta");
        pt.put("item.cosmetics.hats.astronaut.lore", "&7Pronto para a decolagem.");
        pt.put("item.cosmetics.hats.ancient_dragon.name", "&5Dragão Ancião");
        pt.put("item.cosmetics.hats.ancient_dragon.lore", "&7O poder dos dragões.");
        pt.put("item.cosmetics.hats.immortal_wither.name", "&8Wither Imortal");
        pt.put("item.cosmetics.hats.immortal_wither.lore", "&7A escuridão eterna.");
        pt.put("item.cosmetics.hats.warden_skull.name", "&3Crânio do Warden");
        pt.put("item.cosmetics.hats.warden_skull.lore", "&7Silêncio nas profundezas.");
        pt.put("item.cosmetics.hats.apocalypse_crystal.name", "&bCristal do Apocalipse");
        pt.put("item.cosmetics.hats.apocalypse_crystal.lore", "&7Energia instável.");
        pt.put("item.cosmetics.hats.eternal_totem.name", "&eTotem Eterno");
        pt.put("item.cosmetics.hats.eternal_totem.lore", "&7Vida infinita.");
        pt.put("item.cosmetics.hats.void_sword.name", "&5Espada do Vazio");
        pt.put("item.cosmetics.hats.void_sword.lore", "&7Corte dimensional.");
        pt.put("item.cosmetics.hats.storm_aura.name", "&bAura da Tempestade");
        pt.put("item.cosmetics.hats.storm_aura.lore", "&7O poder dos raios.");
        pt.put("item.cosmetics.hats.cosmos_stars.name", "&fEstrelas do Cosmos");
        pt.put("item.cosmetics.hats.cosmos_stars.lore", "&7O universo em sua cabeça.");
        pt.put("item.cosmetics.hats.celestial_moon.name", "&bLua Celestial");
        pt.put("item.cosmetics.hats.celestial_moon.lore", "&7Brilho noturno.");
        pt.put("item.cosmetics.hats.final_judgment_sun.name", "&6Sol do Juízo Final");
        pt.put("item.cosmetics.hats.final_judgment_sun.lore", "&7Calor intenso.");
        pt.put("item.cosmetics.hats.eternity_diamond.name", "&bDiamante da Eternidade");
        pt.put("item.cosmetics.hats.eternity_diamond.lore", "&7Brilho eterno.");
        pt.put("item.cosmetics.hats.netherite_core.name", "&8Núcleo de Netherite");
        pt.put("item.cosmetics.hats.netherite_core.lore", "&7Resistência suprema.");
        pt.put("item.cosmetics.hats.destiny_statue.name", "&6Estátua do Destino");
        pt.put("item.cosmetics.hats.destiny_statue.lore", "&7Seu futuro está escrito.");
        pt.put("item.cosmetics.hats.jeweled_crown.name", "&eCoroa de Joias");
        pt.put("item.cosmetics.hats.jeweled_crown.lore", "&7Riqueza e poder.");
        pt.put("item.cosmetics.hats.flaming_skull.name", "&cCrânio Flamejante");
        pt.put("item.cosmetics.hats.flaming_skull.lore", "&7Pegando fogo!");
        pt.put("item.cosmetics.hats.blaze_head.name", "&6Cabeça de Blaze");
        pt.put("item.cosmetics.hats.blaze_head.lore", "&7Quente ao toque.");
        pt.put("item.cosmetics.hats.enderman_head.name", "&5Cabeça de Enderman");
        pt.put("item.cosmetics.hats.enderman_head.lore", "&7Não olhe nos olhos.");
        pt.put("item.cosmetics.hats.slime_head.name", "&aCabeça de Slime");
        pt.put("item.cosmetics.hats.slime_head.lore", "&7Viscoso.");
        pt.put("item.cosmetics.hats.stylized_creeper.name", "&aCreeper Estilizado");
        pt.put("item.cosmetics.hats.stylized_creeper.lore", "&7Ssssss...");
        pt.put("item.cosmetics.hats.legendary_helmet.name", "&bElmo Lendário");
        pt.put("item.cosmetics.hats.legendary_helmet.lore", "&7Forjado por deuses.");
        pt.put("item.cosmetics.hats.futuristic_helmet.name", "&fElmo Futurista");
        pt.put("item.cosmetics.hats.futuristic_helmet.lore", "&7Tecnologia avançada.");
        pt.put("item.cosmetics.hats.robot_head.name", "&8Cabeça de Robô");
        pt.put("item.cosmetics.hats.robot_head.lore", "&7Beep boop.");
        pt.put("item.cosmetics.hats.alien_head.name", "&aCabeça de Alien");
        pt.put("item.cosmetics.hats.alien_head.lore", "&7De outro planeta.");
        pt.put("item.cosmetics.hats.demon_horns.name", "&cChifres Demoníacos");
        pt.put("item.cosmetics.hats.demon_horns.lore", "&7Assustador.");
        pt.put("item.cosmetics.hats.ram_horns.name", "&fChifres de Carneiro");
        pt.put("item.cosmetics.hats.ram_horns.lore", "&7Teimosia.");
        pt.put("item.cosmetics.hats.dark_aura.name", "&8Aura Sombria");
        pt.put("item.cosmetics.hats.dark_aura.lore", "&7Trevas.");
        pt.put("item.cosmetics.hats.ice_aura.name", "&bAura de Gelo");
        pt.put("item.cosmetics.hats.ice_aura.lore", "&7Congelante.");
        pt.put("item.cosmetics.hats.floating_cloud.name", "&fNuvem Flutuante");
        pt.put("item.cosmetics.hats.floating_cloud.lore", "&7Leve como o ar.");
        pt.put("item.cosmetics.hats.eye_of_ender.name", "&5Olho do Fim");
        pt.put("item.cosmetics.hats.eye_of_ender.lore", "&7Tudo vê.");
        pt.put("item.cosmetics.hats.floating_gold_block.name", "&eBloco de Ouro");
        pt.put("item.cosmetics.hats.floating_gold_block.lore", "&7Precioso.");
        pt.put("item.cosmetics.hats.ender_chest.name", "&5Baú do Fim");
        pt.put("item.cosmetics.hats.ender_chest.lore", "&7Segredos guardados.");
        pt.put("item.cosmetics.hats.magic_book.name", "&dLivro Mágico");
        pt.put("item.cosmetics.hats.magic_book.lore", "&7Conhecimento arcano.");

        pt.put("item.cosmetics.hats.floating_clock.name", "&eRelógio Flutuante");
        pt.put("item.cosmetics.hats.floating_clock.lore", "&7O tempo não para.");
        pt.put("item.cosmetics.hats.magic_hourglass.name", "&bAmpulheta Mágica");
        pt.put("item.cosmetics.hats.magic_hourglass.lore", "&7Areias do tempo.");
        pt.put("item.cosmetics.hats.floating_music_disc.name", "&8Disco de Música");
        pt.put("item.cosmetics.hats.floating_music_disc.lore", "&7Ritmo no ar.");
        pt.put("item.cosmetics.hats.animated_music_notes.name", "&dNotas Musicais");
        pt.put("item.cosmetics.hats.animated_music_notes.lore", "&7Sinfonia visual.");
        pt.put("item.cosmetics.hats.classic_top_hat.name", "&8Cartola Clássica");
        pt.put("item.cosmetics.hats.classic_top_hat.lore", "&7Elegância atemporal.");
        pt.put("item.cosmetics.hats.fedora_hat.name", "&6Chapéu Fedora");
        pt.put("item.cosmetics.hats.fedora_hat.lore", "&7Estilo detetive.");
        pt.put("item.cosmetics.hats.wizard_hat.name", "&5Chapéu de Mago");
        pt.put("item.cosmetics.hats.wizard_hat.lore", "&7Poder místico.");
        pt.put("item.cosmetics.hats.straw_hat.name", "&eChapéu de Palha");
        pt.put("item.cosmetics.hats.straw_hat.lore", "&7Para dias ensolarados.");
        pt.put("item.cosmetics.hats.knight_helmet.name", "&7Elmo de Cavaleiro");
        pt.put("item.cosmetics.hats.knight_helmet.lore", "&7Proteção real.");
        pt.put("item.cosmetics.hats.pirate_hat.name", "&8Chapéu de Pirata");
        pt.put("item.cosmetics.hats.pirate_hat.lore", "&7Ahoy, capitão!");
        pt.put("item.cosmetics.hats.captain_hat.name", "&fChapéu de Capitão");
        pt.put("item.cosmetics.hats.captain_hat.lore", "&7Comandante dos mares.");
        pt.put("item.cosmetics.hats.cowboy_hat.name", "&6Chapéu de Cowboy");
        pt.put("item.cosmetics.hats.cowboy_hat.lore", "&7Oest selvagem.");
        pt.put("item.cosmetics.hats.farmer_hat.name", "&eChapéu de Fazendeiro");
        pt.put("item.cosmetics.hats.farmer_hat.lore", "&7Trabalho no campo.");
        pt.put("item.cosmetics.hats.chef_hat.name", "&fChapéu de Chef");
        pt.put("item.cosmetics.hats.chef_hat.lore", "&7Mestre da cozinha.");
        pt.put("item.cosmetics.hats.birthday_hat.name", "&dChapéu de Aniversário");
        pt.put("item.cosmetics.hats.birthday_hat.lore", "&7Parabéns pra você!");
        pt.put("item.cosmetics.hats.santa_hat.name", "&cGorro de Natal");
        pt.put("item.cosmetics.hats.santa_hat.lore", "&7Ho ho ho!");
        pt.put("item.cosmetics.hats.halloween_pumpkin.name", "&6Abóbora de Halloween");
        pt.put("item.cosmetics.hats.halloween_pumpkin.lore", "&7Doces ou travessuras?");
        pt.put("item.cosmetics.hats.floating_sunglasses.name", "&8Óculos de Sol");
        pt.put("item.cosmetics.hats.floating_sunglasses.lore", "&7Estilo descolado.");
        pt.put("item.cosmetics.hats.floating_mustache.name", "&8Bigode Flutuante");
        pt.put("item.cosmetics.hats.floating_mustache.lore", "&7Um toque de classe.");
        pt.put("item.cosmetics.hats.monocle.name", "&eMonóculo");
        pt.put("item.cosmetics.hats.monocle.lore", "&7Sofisticação pura.");
        pt.put("item.cosmetics.hats.ninja_mask.name", "&8Máscara Ninja");
        pt.put("item.cosmetics.hats.ninja_mask.lore", "&7Sombra silenciosa.");
        pt.put("item.cosmetics.hats.samurai_mask.name", "&cMáscara Samurai");
        pt.put("item.cosmetics.hats.samurai_mask.lore", "&7Honra e coragem.");
        pt.put("item.cosmetics.hats.gas_mask.name", "&7Máscara de Gás");
        pt.put("item.cosmetics.hats.gas_mask.lore", "&7Proteção tóxica.");
        pt.put("item.cosmetics.hats.cat_ears.name", "&dOrelhas de Gato");
        pt.put("item.cosmetics.hats.cat_ears.lore", "&7Miau!");
        pt.put("item.cosmetics.hats.bunny_ears.name", "&fOrelhas de Coelho");
        pt.put("item.cosmetics.hats.bunny_ears.lore", "&7Pule de alegria.");
        pt.put("item.cosmetics.hats.banana_hat.name", "&eChapéu de Banana");
        pt.put("item.cosmetics.hats.banana_hat.lore", "&7Muita potássio!");
        pt.put("item.cosmetics.hats.golden_apple_hat.name", "&eMaçã Dourada");
        pt.put("item.cosmetics.hats.golden_apple_hat.lore", "&7Poder regenerativo.");
        pt.put("item.cosmetics.hats.red_mushroom_hat.name", "&cCogumelo Vermelho");
        pt.put("item.cosmetics.hats.red_mushroom_hat.lore", "&7Clássico da floresta.");
        pt.put("item.cosmetics.hats.blue_mushroom_hat.name", "&bCogumelo Azul");
        pt.put("item.cosmetics.hats.blue_mushroom_hat.lore", "&7Raro e místico.");
        pt.put("item.cosmetics.hats.floating_flower.name", "&eFlor Flutuante");
        pt.put("item.cosmetics.hats.floating_flower.lore", "&7A beleza da natureza.");
        pt.put("item.cosmetics.hats.flower_crown.name", "&dCoroa de Flores");
        pt.put("item.cosmetics.hats.flower_crown.lore", "&7Paz e amor.");
        pt.put("item.cosmetics.hats.floating_gift.name", "&cPresente Flutuante");
        pt.put("item.cosmetics.hats.floating_gift.lore", "&7Uma surpresa para você.");

        
        pt.put("item.cosmetics.clothes.citizen.name", "&7Traje Civil");
        pt.put("item.cosmetics.clothes.citizen.lore", "&7Roupa comum do dia a dia.");
        pt.put("item.cosmetics.clothes.peasant.name", "&6Traje Camponês");
        pt.put("item.cosmetics.clothes.peasant.lore", "&7Simples e confortável.");
        pt.put("item.cosmetics.clothes.apprentice.name", "&bTraje de Aprendiz");
        pt.put("item.cosmetics.clothes.apprentice.lore", "&7Para quem está começando.");
        pt.put("item.cosmetics.clothes.eclipse.name", "&5Armadura do Eclipse");
        pt.put("item.cosmetics.clothes.eclipse.lore", "&7Escura como a noite.");
        pt.put("item.cosmetics.clothes.supernova.name", "&dArmadura Supernova");
        pt.put("item.cosmetics.clothes.supernova.lore", "&7Explosão de cores.");
        pt.put("item.cosmetics.clothes.horizon.name", "&1Horizonte de Eventos");
        pt.put("item.cosmetics.clothes.horizon.lore", "&7Sem retorno.");
        pt.put("item.cosmetics.clothes.singularity.name", "&0Singularidade");
        pt.put("item.cosmetics.clothes.singularity.lore", "&7Ponto foca infinito.");
        pt.put("item.cosmetics.clothes.emperor.name", "&5Imperador Galáctico");
        pt.put("item.cosmetics.clothes.emperor.lore", "&7Governante dos astros.");
        pt.put("item.cosmetics.clothes.rainbow.name", "&fArmadura Arco-íris");
        pt.put("item.cosmetics.clothes.rainbow.lore", "&7Todas as cores.");
        pt.put("item.cosmetics.clothes.nebula.name", "&bNebulosa");
        pt.put("item.cosmetics.clothes.nebula.lore", "&7Gás e poeira estelar.");
        pt.put("item.cosmetics.clothes.void_guardian.name", "&8Guardião do Vazio");
        pt.put("item.cosmetics.clothes.void_guardian.lore", "&7Protegendo o nada.");
        pt.put("item.cosmetics.clothes.explorer.name", "&fExplorador Espacial");
        pt.put("item.cosmetics.clothes.explorer.lore", "&7Novos mundos.");
        pt.put("item.cosmetics.clothes.plasma.name", "&3Plasma");
        pt.put("item.cosmetics.clothes.plasma.lore", "&7Estado da matéria.");
        pt.put("item.cosmetics.clothes.moon_orbit.name", "&7Órbita Lunar");
        pt.put("item.cosmetics.clothes.moon_orbit.lore", "&7Gravidade.");
        pt.put("item.cosmetics.clothes.adventurer.name", "&6Aventureiro");
        pt.put("item.cosmetics.clothes.adventurer.lore", "&7Sempre em busca.");
        pt.put("item.cosmetics.clothes.hunter.name", "&2Caçador");
        pt.put("item.cosmetics.clothes.hunter.lore", "&7Na espreita.");
        pt.put("item.cosmetics.clothes.mercenary.name", "&4Mercenário");
        pt.put("item.cosmetics.clothes.mercenary.lore", "&7Por contrato.");
        pt.put("item.cosmetics.clothes.traveler.name", "&eViajante");
        pt.put("item.cosmetics.clothes.traveler.lore", "&7Sem destino.");
        pt.put("item.cosmetics.clothes.artisan.name", "&6Artesão");
        pt.put("item.cosmetics.clothes.artisan.lore", "&7Mãos habilidosas.");

        
        pt.put("item.cosmetics.medals.veteran.name", "&6Veterano");
        pt.put("item.cosmetics.medals.veteran.lore", "&7Jogou por muito tempo.");
        pt.put("item.cosmetics.medals.combatant.name", "&cCombatente");
        pt.put("item.cosmetics.medals.combatant.lore", "&7Guerreiro nato.");
        pt.put("item.cosmetics.medals.strategist.name", "&bEstrategista");
        pt.put("item.cosmetics.medals.strategist.lore", "&7Mente brilhante.");
        pt.put("item.cosmetics.medals.leader.name", "&aLíder");
        pt.put("item.cosmetics.medals.leader.lore", "&7Nato para comandar.");
        pt.put("item.cosmetics.medals.friend.name", "&dAmigo");
        pt.put("item.cosmetics.medals.friend.lore", "&7Todos gostam.");
        pt.put("item.cosmetics.medals.vip.name", "&eVIP");
        pt.put("item.cosmetics.medals.vip.lore", "&7Apoiador do servidor.");
        pt.put("item.cosmetics.clothes.peasant.name", "&6Traje Camponês");
        pt.put("item.cosmetics.clothes.peasant.lore", "&7Simples e confortável.");
        pt.put("item.cosmetics.clothes.apprentice.name", "&bTraje de Aprendiz");
        pt.put("item.cosmetics.clothes.apprentice.lore", "&7Para quem está começando.");
        pt.put("item.cosmetics.clothes.eclipse.name", "&5Armadura do Eclipse");
        pt.put("item.cosmetics.clothes.eclipse.lore", "&7Escura como a noite.");
        pt.put("item.cosmetics.clothes.supernova.name", "&dArmadura Supernova");
        pt.put("item.cosmetics.clothes.supernova.lore", "&7Explosão de cores.");

        
        pt.put("item.cosmetics.capes.dragon.name", "&0Capa de Dragão");
        pt.put("item.cosmetics.capes.dragon.lore", "&7A capa do fim.");
        pt.put("item.cosmetics.capes.creeper.name", "&aCapa de Creeper");
        pt.put("item.cosmetics.capes.creeper.lore", "&7Explosiva.");
        pt.put("item.cosmetics.capes.mojang.name", "&cCapa da Mojang");
        pt.put("item.cosmetics.capes.mojang.lore", "&7Clássica.");
        pt.put("item.cosmetics.capes.globe.name", "&9Capa do Globo");
        pt.put("item.cosmetics.capes.globe.lore", "&7Mundial.");
        pt.put("item.cosmetics.capes.sun.name", "&eCapa do Sol");
        pt.put("item.cosmetics.capes.sun.lore", "&7Brilhante.");
        pt.put("item.cosmetics.capes.void.name", "&5Capa do Vazio");
        pt.put("item.cosmetics.capes.void.lore", "&7Escuridão profunda.");

        
        pt.put("menu.pet.selection.title", "Selecionar Mascote");
        pt.put("item.cosmetics.selection.pets.name", "&aPets Vanilla");
        pt.put("item.cosmetics.selection.pets.lore", "&7Mascotes do Minecraft clássico.");
        pt.put("item.cosmetics.selection.companions.name", "&bCompanheiros");
        pt.put("item.cosmetics.selection.companions.lore", "&7Miniaturas personalizadas.");

        
        pt.put("item.cosmetics.pets.horse.name", "&6Cavalo de Estimação");
        pt.put("item.cosmetics.pets.horse.lore", "&7Seu fiel corcel.");
        pt.put("item.cosmetics.pets.irongolem.name", "&fGolem de Ferro");
        pt.put("item.cosmetics.pets.irongolem.lore", "&7Forte e protetor.");
        pt.put("item.cosmetics.pets.snowgolem.name", "&fGolem de Neve");
        pt.put("item.cosmetics.pets.snowgolem.lore", "&7Boneco de neve vivo.");
        pt.put("item.cosmetics.pets.villager.name", "&aAldeão");
        pt.put("item.cosmetics.pets.villager.lore", "&7Hmmm.");
        pt.put("item.cosmetics.pets.mooshroom.name", "&cCoguvaca");
        pt.put("item.cosmetics.pets.mooshroom.lore", "&7Vaca com cogumelos.");
        pt.put("item.cosmetics.pets.wolf.name", "&7Lobo");
        pt.put("item.cosmetics.pets.wolf.lore", "&7O melhor amigo.");
        pt.put("item.cosmetics.pets.ocelot.name", "&eJaguatirica");
        pt.put("item.cosmetics.pets.ocelot.lore", "&7Rápida e ágil.");
        pt.put("item.cosmetics.pets.bat.name", "&8Morcego");
        pt.put("item.cosmetics.pets.bat.lore", "&7Voa na escuridão.");
        pt.put("item.cosmetics.pets.pig.name", "&dPorco");
        pt.put("item.cosmetics.pets.pig.lore", "&7Oinc Oinc.");
        pt.put("item.cosmetics.pets.cow.name", "&fVaca");
        pt.put("item.cosmetics.pets.cow.lore", "&7Muuuu.");
        pt.put("item.cosmetics.pets.sheep.name", "&fOvelha");
        pt.put("item.cosmetics.pets.sheep.lore", "&7Macia.");
        pt.put("item.cosmetics.pets.chicken.name", "&fGalinha");
        pt.put("item.cosmetics.pets.chicken.lore", "&7Poc poc.");
        pt.put("item.cosmetics.pets.rabbit.name", "&fCoelho");
        pt.put("item.cosmetics.pets.rabbit.lore", "&7Saltitante.");
        pt.put("item.cosmetics.pets.skeleton.name", "&7Esqueleto");
        pt.put("item.cosmetics.pets.skeleton.lore", "&7Cuidado com o arco.");
        pt.put("item.cosmetics.pets.zombie.name", "&2Zumbi");
        pt.put("item.cosmetics.pets.zombie.lore", "&7Cérebrooos.");
        pt.put("item.cosmetics.pets.creeper.name", "&aCreeper");
        pt.put("item.cosmetics.pets.creeper.lore", "&7Ssssss.");
        pt.put("item.cosmetics.pets.enderman.name", "&5Enderman");
        pt.put("item.cosmetics.pets.enderman.lore", "&7Teleportador.");
        pt.put("item.cosmetics.pets.squid.name", "&1Lula");
        pt.put("item.cosmetics.pets.squid.lore", "&7Das profundezas.");
        pt.put("item.cosmetics.pets.guardian.name", "&bGuardião");
        pt.put("item.cosmetics.pets.guardian.lore", "&7Olho laser.");
        pt.put("item.cosmetics.pets.ghast.name", "&fGhast");
        pt.put("item.cosmetics.pets.ghast.lore", "&7Choro fantasmagórico.");
        pt.put("item.cosmetics.pets.wither.name", "&8Wither");
        pt.put("item.cosmetics.pets.wither.lore", "&7O chefe.");
        pt.put("item.cosmetics.pets.spider.name", "&8Aranha");
        pt.put("item.cosmetics.pets.spider.lore", "&7Escaladora.");
        pt.put("item.cosmetics.pets.cavespider.name", "&1Aranha da Caverna");
        pt.put("item.cosmetics.pets.cavespider.lore", "&7Venenosa.");
        pt.put("item.cosmetics.pets.slime.name", "&aSlime");
        pt.put("item.cosmetics.pets.slime.lore", "&7Saltitante e verde.");
        pt.put("item.cosmetics.pets.magmacube.name", "&cCubo de Magma");
        pt.put("item.cosmetics.pets.magmacube.lore", "&7Quente e saltitante.");
        pt.put("item.cosmetics.pets.witch.name", "&5Bruxa");
        pt.put("item.cosmetics.pets.witch.lore", "&7Hehehe.");
        pt.put("item.cosmetics.pets.silverfish.name", "&7Traça");
        pt.put("item.cosmetics.pets.silverfish.lore", "&7Pequena e irritante.");
        pt.put("item.cosmetics.pets.endermite.name", "&5Endermite");
        pt.put("item.cosmetics.pets.endermite.lore", "&7Visitante do Fim.");
        pt.put("item.cosmetics.pets.blaze.name", "&6Blaze");
        pt.put("item.cosmetics.pets.blaze.lore", "&7Em chamas.");
        pt.put("item.cosmetics.pets.pigzombie.name", "&dPorco Zumbi");
        pt.put("item.cosmetics.pets.pigzombie.lore", "&7Neutro... por enquanto.");

        
        pt.put("item.cosmetics.particles.note.name", "&dNotas Musicais");
        pt.put("item.cosmetics.particles.note.lore", "&7Siga o ritmo.");
        pt.put("item.cosmetics.particles.heart.name", "&cCorações");
        pt.put("item.cosmetics.particles.heart.lore", "&7Espalhe o amor.");
        pt.put("item.cosmetics.particles.slime.name", "&aSlime");
        pt.put("item.cosmetics.particles.slime.lore", "&7Rastro pegajoso.");
        pt.put("item.cosmetics.particles.halo.name", "&eAureola");
        pt.put("item.cosmetics.particles.halo.lore", "&7Toque angelical.");
        pt.put("item.cosmetics.particles.helix.name", "&bHélice");
        pt.put("item.cosmetics.particles.helix.lore", "&7DNA espiral.");
        pt.put("item.cosmetics.particles.ring.name", "&3Anéis");
        pt.put("item.cosmetics.particles.ring.lore", "&7Órbitas circulares.");
        pt.put("item.cosmetics.particles.star.name", "&fEstrela");
        pt.put("item.cosmetics.particles.star.lore", "&7Brilho estelar.");
        pt.put("item.cosmetics.particles.sphere.name", "&cEsfera");
        pt.put("item.cosmetics.particles.sphere.lore", "&7Globo de energia.");
        pt.put("item.cosmetics.particles.aurora.name", "&bAurora");
        pt.put("item.cosmetics.particles.aurora.lore", "&7Luzes do norte.");
        pt.put("item.cosmetics.particles.tornado.name", "&7Tornado");
        pt.put("item.cosmetics.particles.tornado.lore", "&7Força do vento.");
        pt.put("item.cosmetics.particles.vortex.name", "&8Vortex");
        pt.put("item.cosmetics.particles.vortex.lore", "&7Buraco negro.");
        pt.put("item.cosmetics.particles.rain.name", "&9Chuva");
        pt.put("item.cosmetics.particles.rain.lore", "&7Tempestade pessoal.");
        pt.put("item.cosmetics.particles.wings.name", "&fAsas");
        pt.put("item.cosmetics.particles.wings.lore", "&7Anjo caído.");
        pt.put("item.cosmetics.particles.eye.name", "&5Olho");
        pt.put("item.cosmetics.particles.eye.lore", "&7Vigilância constante.");
        pt.put("item.cosmetics.particles.mob.name", "&6Mob");
        pt.put("item.cosmetics.particles.mob.lore", "&7Essência de criaturas.");
        pt.put("item.cosmetics.particles.heavy.name", "&7Pesado");
        pt.put("item.cosmetics.particles.heavy.lore", "&7Fumaça densa.");
        pt.put("item.cosmetics.particles.enchant.name", "&dEncantamento");
        pt.put("item.cosmetics.particles.enchant.lore", "&7Poder arcano.");
        pt.put("item.cosmetics.particles.portal.name", "&5Portal");
        pt.put("item.cosmetics.particles.portal.lore", "&7Viagem dimensional.");
        pt.put("item.cosmetics.particles.endrod.name", "&fEnd Rod");
        pt.put("item.cosmetics.particles.endrod.lore", "&7Luz do End.");
        pt.put("item.cosmetics.particles.spell.name", "&dPoção");
        pt.put("item.cosmetics.particles.spell.lore", "&7Efeitos mágicos.");
        pt.put("item.cosmetics.particles.witch.name", "&5Bruxa");
        pt.put("item.cosmetics.particles.witch.lore", "&7Magia negra.");
        pt.put("item.cosmetics.particles.magic.name", "&bMágico");
        pt.put("item.cosmetics.particles.magic.lore", "&7Truques visuais.");
        pt.put("item.cosmetics.particles.dragonbreath.name", "&5Bafo de Dragão");
        pt.put("item.cosmetics.particles.dragonbreath.lore", "&7Fogo roxo.");
        pt.put("item.cosmetics.particles.totem.name", "&aTotem");
        pt.put("item.cosmetics.particles.totem.lore", "&7Imortalidade.");
        pt.put("item.cosmetics.particles.damage.name", "&cDano");
        pt.put("item.cosmetics.particles.damage.lore", "&7Sangue e dor.");
        pt.put("item.cosmetics.particles.light.name", "&eLuz");
        pt.put("item.cosmetics.particles.light.lore", "&7Iluminação.");
        pt.put("item.cosmetics.particles.flame.name", "&6Chama");

        
        pt.put("item.cosmetics.miniatures.earth.name", "&2Terra");
        pt.put("item.cosmetics.miniatures.earth.lore", "&7O planeta azul.");
        pt.put("item.cosmetics.miniatures.sun.name", "&eSol");
        pt.put("item.cosmetics.miniatures.sun.lore", "&7Quente.");
        pt.put("item.cosmetics.miniatures.moon.name", "&fLua");
        pt.put("item.cosmetics.miniatures.moon.lore", "&7Fase lunar.");
        pt.put("item.cosmetics.miniatures.ghast.name", "&fGhast");
        pt.put("item.cosmetics.miniatures.ghast.lore", "&7Pequeno fantasma.");
        pt.put("item.cosmetics.miniatures.slime.name", "&aSlime");
        pt.put("item.cosmetics.miniatures.slime.lore", "&7Saltitante.");
        pt.put("item.cosmetics.miniatures.creeper.name", "&aCreeper");
        pt.put("item.cosmetics.miniatures.creeper.lore", "&7Explosivo.");
        pt.put("item.cosmetics.miniatures.zombie.name", "&2Zumbi");
        pt.put("item.cosmetics.miniatures.zombie.lore", "&7Morto-vivo.");
        pt.put("item.cosmetics.miniatures.enderman.name", "&5Enderman");
        pt.put("item.cosmetics.miniatures.enderman.lore", "&7Misterioso.");
        pt.put("item.cosmetics.miniatures.phantom.name", "&9Phantom");
        pt.put("item.cosmetics.miniatures.phantom.lore", "&7Terror dos céus.");
        pt.put("item.cosmetics.miniatures.blaze.name", "&6Blaze");
        pt.put("item.cosmetics.miniatures.blaze.lore", "&7Flamejante.");
        pt.put("item.cosmetics.miniatures.eye.name", "&5Olho");
        pt.put("item.cosmetics.miniatures.eye.lore", "&7Observando.");
        pt.put("item.cosmetics.miniatures.youtube.name", "&cYouTube");
        pt.put("item.cosmetics.miniatures.youtube.lore", "&7Inscreva-se!");
        pt.put("item.cosmetics.miniatures.twitch.name", "&5Twitch");
        pt.put("item.cosmetics.miniatures.twitch.lore", "&7Ao vivo.");
        pt.put("item.cosmetics.miniatures.toad.name", "&aToad");
        pt.put("item.cosmetics.miniatures.toad.lore", "&7O cogumelo amigo.");
        pt.put("item.cosmetics.miniatures.mario.name", "&cMario");
        pt.put("item.cosmetics.miniatures.mario.lore", "&7O encanador.");
        pt.put("item.cosmetics.miniatures.yoshi.name", "&aYoshi");
        pt.put("item.cosmetics.miniatures.yoshi.lore", "&7O dinossauro.");
        pt.put("item.cosmetics.miniatures.pikachu.name", "&ePikachu");
        pt.put("item.cosmetics.miniatures.pikachu.lore", "&7Choque do trovão!");
        pt.put("item.cosmetics.miniatures.charizard.name", "&6Charizard");
        pt.put("item.cosmetics.miniatures.charizard.lore", "&7Fogo!");
        pt.put("item.cosmetics.miniatures.plankton.name", "&2Plankton");
        pt.put("item.cosmetics.miniatures.plankton.lore", "&7Vilão pequeno.");
        pt.put("item.cosmetics.miniatures.penguin.name", "&fPinguim");
        pt.put("item.cosmetics.miniatures.penguin.lore", "&7Fofinho.");
        pt.put("item.cosmetics.miniatures.nerd.name", "&eNerd");
        pt.put("item.cosmetics.miniatures.nerd.lore", "&7Inteligente.");
        pt.put("item.cosmetics.miniatures.robot.name", "&7Robô");
        pt.put("item.cosmetics.miniatures.robot.lore", "&7Futurista.");
        pt.put("item.cosmetics.miniatures.dragon.name", "&5Dragão");
        pt.put("item.cosmetics.miniatures.dragon.lore", "&7Lendário.");
        pt.put("item.cosmetics.miniatures.warden.name", "&3Warden");
        pt.put("item.cosmetics.miniatures.warden.lore", "&7Guardião.");
        pt.put("item.cosmetics.miniatures.freddy.name", "&6Freddy");
        pt.put("item.cosmetics.miniatures.freddy.lore", "&7FNAF.");
        pt.put("item.cosmetics.miniatures.chica.name", "&eChica");
        pt.put("item.cosmetics.miniatures.chica.lore", "&7Comer pizza.");
        pt.put("item.cosmetics.miniatures.bonnie.name", "&5Bonnie");
        pt.put("item.cosmetics.miniatures.bonnie.lore", "&7Guitarrista.");
        pt.put("item.cosmetics.miniatures.foxy.name", "&cFoxy");
        pt.put("item.cosmetics.miniatures.foxy.lore", "&7O pirata.");
        pt.put("item.cosmetics.miniatures.sonic.name", "&9Sonic");
        pt.put("item.cosmetics.miniatures.sonic.lore", "&7Rápido!");
        pt.put("item.cosmetics.miniatures.brasil.name", "&aBrasil");
        pt.put("item.cosmetics.miniatures.brasil.lore", "&7Patriota.");

        
        pt.put("item.cosmetics.morphs.mooshroom.name", "&cCoguvaca");
        pt.put("item.cosmetics.morphs.mooshroom.lore", "&7Transformação.");
        pt.put("item.cosmetics.morphs.villager.name", "&aAldeão");
        pt.put("item.cosmetics.morphs.villager.lore", "&7Hmmm.");
        pt.put("item.cosmetics.morphs.wolf.name", "&7Lobo");
        pt.put("item.cosmetics.morphs.wolf.lore", "&7Transformação.");
        pt.put("item.cosmetics.morphs.ocelot.name", "&eJaguatirica");
        pt.put("item.cosmetics.morphs.ocelot.lore", "&7Transformação.");
        pt.put("item.cosmetics.morphs.bat.name", "&8Morcego");
        pt.put("item.cosmetics.morphs.bat.lore", "&7Transformação.");
        pt.put("item.cosmetics.morphs.pig.name", "&dPorco");
        pt.put("item.cosmetics.morphs.pig.lore", "&7Transformação.");
        pt.put("item.cosmetics.morphs.cow.name", "&fVaca");
        pt.put("item.cosmetics.morphs.cow.lore", "&7Transformação.");
        pt.put("item.cosmetics.morphs.sheep.name", "&fOvelha");
        pt.put("item.cosmetics.morphs.sheep.lore", "&7Transformação.");
        pt.put("item.cosmetics.morphs.chicken.name", "&fGalinha");
        pt.put("item.cosmetics.morphs.chicken.lore", "&7Transformação.");
        pt.put("item.cosmetics.morphs.rabbit.name", "&fCoelho");
        pt.put("item.cosmetics.morphs.rabbit.lore", "&7Transformação.");
        pt.put("item.cosmetics.morphs.zombie.name", "&2Zumbi");
        pt.put("item.cosmetics.morphs.zombie.lore", "&7Transformação.");
        pt.put("item.cosmetics.morphs.skeleton.name", "&7Esqueleto");
        pt.put("item.cosmetics.morphs.skeleton.lore", "&7Transformação.");
        pt.put("item.cosmetics.morphs.creeper.name", "&aCreeper");
        pt.put("item.cosmetics.morphs.creeper.lore", "&7Transformação.");
        pt.put("item.cosmetics.morphs.spider.name", "&8Aranha");
        pt.put("item.cosmetics.morphs.spider.lore", "&7Transformação.");
        pt.put("item.cosmetics.morphs.enderman.name", "&5Enderman");
        pt.put("item.cosmetics.morphs.enderman.lore", "&7Transformação.");
        pt.put("item.cosmetics.particles.flame.lore", "&7Fogo ardente.");
        pt.put("item.cosmetics.particles.cloud.name", "&fNuvem");
        pt.put("item.cosmetics.particles.cloud.lore", "&7Caminhe no céu.");
        pt.put("item.cosmetics.particles.ink.name", "&8Tinta");
        pt.put("item.cosmetics.particles.ink.lore", "&7Lula.");
        pt.put("item.cosmetics.particles.shadow.name", "&8Sombra");
        pt.put("item.cosmetics.particles.shadow.lore", "&7Escuridão.");
        pt.put("item.cosmetics.particles.happy.name", "&aFeliz");
        pt.put("item.cosmetics.particles.happy.lore", "&7Aldeão alegre.");
        pt.put("item.cosmetics.particles.souls.name", "&7Almas");
        pt.put("item.cosmetics.particles.souls.lore", "&7Espíritos perdidos.");
        pt.put("item.cosmetics.particles.magma.name", "&cMagma");
        pt.put("item.cosmetics.particles.magma.lore", "&7Lava sólida.");
        pt.put("item.cosmetics.particles.sand.name", "&eAreia");
        pt.put("item.cosmetics.particles.sand.lore", "&7Deserto.");
        pt.put("item.cosmetics.particles.redstone.name", "&cRedstone");
        pt.put("item.cosmetics.particles.redstone.lore", "&7Energia.");
        pt.put("item.cosmetics.particles.swamp.name", "&2Pântano");
        pt.put("item.cosmetics.particles.swamp.lore", "&7Lodo.");
        pt.put("item.cosmetics.particles.crit.name", "&6Crítico");
        pt.put("item.cosmetics.particles.crit.lore", "&7Golpe certeiro.");
        pt.put("item.cosmetics.particles.smoke.name", "&7Fumaça");
        pt.put("item.cosmetics.particles.smoke.lore", "&7Névoa.");
        pt.put("item.cosmetics.particles.splash.name", "&bSplash");
        pt.put("item.cosmetics.particles.splash.lore", "&7Água.");
        pt.put("item.cosmetics.particles.sparks.name", "&eFaíscas");
        pt.put("item.cosmetics.particles.sparks.lore", "&7Eletricidade.");
        pt.put("item.cosmetics.particles.snow.name", "&fNeve");
        pt.put("item.cosmetics.particles.snow.lore", "&7Inverno.");
        pt.put("item.cosmetics.particles.lava.name", "&cLava");
        pt.put("item.cosmetics.particles.lava.lore", "&7Calor extremo.");
        pt.put("item.cosmetics.particles.glyph.name", "&dGlifo");
        pt.put("item.cosmetics.particles.glyph.lore", "&7Escrita antiga.");

        
        pt.put("item.cosmetics.miniatures.earth.name", "&2Mini Terra");
        pt.put("item.cosmetics.miniatures.earth.lore", "&7O mundo em suas mãos.");
        pt.put("item.cosmetics.miniatures.sun.name", "&6Mini Sol");
        pt.put("item.cosmetics.miniatures.sun.lore", "&7Brilhante e quente.");
        pt.put("item.cosmetics.miniatures.moon.name", "&fMini Lua");
        pt.put("item.cosmetics.miniatures.moon.lore", "&7Sombra da noite.");
        pt.put("item.cosmetics.miniatures.ghast.name", "&fMini Ghast");
        pt.put("item.cosmetics.miniatures.ghast.lore", "&7Pequeno choro.");
        pt.put("item.cosmetics.miniatures.slime.name", "&aMini Slime");
        pt.put("item.cosmetics.miniatures.slime.lore", "&7Pulo pequeno.");
        pt.put("item.cosmetics.miniatures.creeper.name", "&2Mini Creeper");
        pt.put("item.cosmetics.miniatures.creeper.lore", "&7Explosão minúscula.");
        pt.put("item.cosmetics.miniatures.zombie.name", "&2Mini Zumbi");
        pt.put("item.cosmetics.miniatures.zombie.lore", "&7Pequeno morto-vivo.");
        pt.put("item.cosmetics.miniatures.enderman.name", "&5Mini Enderman");
        pt.put("item.cosmetics.miniatures.enderman.lore", "&7Teletransporte curto.");
        pt.put("item.cosmetics.miniatures.phantom.name", "&bMini Phantom");
        pt.put("item.cosmetics.miniatures.phantom.lore", "&7Terror dos céus.");
        pt.put("item.cosmetics.miniatures.blaze.name", "&6Mini Blaze");
        pt.put("item.cosmetics.miniatures.blaze.lore", "&7Pequena chama.");
        pt.put("item.cosmetics.miniatures.eye.name", "&5Mini Olho");
        pt.put("item.cosmetics.miniatures.eye.lore", "&7Te observando.");
        pt.put("item.cosmetics.miniatures.youtube.name", "&cMini YouTube");
        pt.put("item.cosmetics.miniatures.youtube.lore", "&7Inscreva-se!");
        pt.put("item.cosmetics.miniatures.twitch.name", "&5Mini Twitch");
        pt.put("item.cosmetics.miniatures.twitch.lore", "&7Ao vivo agora!");
        pt.put("item.cosmetics.miniatures.toad.name", "&fMini Toad");
        pt.put("item.cosmetics.miniatures.toad.lore", "&7Cogumelo amigo.");
        pt.put("item.cosmetics.miniatures.mario.name", "&cMini Mario");
        pt.put("item.cosmetics.miniatures.mario.lore", "&7It's a me!");
        pt.put("item.cosmetics.miniatures.yoshi.name", "&aMini Yoshi");
        pt.put("item.cosmetics.miniatures.yoshi.lore", "&7Montaria fiel.");
        pt.put("item.cosmetics.miniatures.pikachu.name", "&eMini Pikachu");
        pt.put("item.cosmetics.miniatures.pikachu.lore", "&7Choque do trovão!");
        pt.put("item.cosmetics.miniatures.charizard.name", "&6Mini Charizard");
        pt.put("item.cosmetics.miniatures.charizard.lore", "&7Lança-chamas!");
        pt.put("item.cosmetics.miniatures.plankton.name", "&2Mini Plankton");
        pt.put("item.cosmetics.miniatures.plankton.lore", "&7O plano mestre.");
        pt.put("item.cosmetics.miniatures.penguin.name", "&fMini Pinguim");
        pt.put("item.cosmetics.miniatures.penguin.lore", "&7Deslizando no gelo.");
        pt.put("item.cosmetics.miniatures.nerd.name", "&eMini Nerd");
        pt.put("item.cosmetics.miniatures.nerd.lore", "&7Na verdade...");
        pt.put("item.cosmetics.miniatures.robot.name", "&7Mini Robô");
        pt.put("item.cosmetics.miniatures.robot.lore", "&7Inteligência artificial.");
        pt.put("item.cosmetics.miniatures.dragon.name", "&5Mini Dragão");
        pt.put("item.cosmetics.miniatures.dragon.lore", "&7Soberano dos céus.");
        pt.put("item.cosmetics.miniatures.warden.name", "&3Mini Warden");
        pt.put("item.cosmetics.miniatures.warden.lore", "&7Guardião das profundezas.");
        pt.put("item.cosmetics.miniatures.freddy.name", "&6Mini Freddy");
        pt.put("item.cosmetics.miniatures.freddy.lore", "&7Cinco noites...");
        pt.put("item.cosmetics.miniatures.chica.name", "&eMini Chica");
        pt.put("item.cosmetics.miniatures.chica.lore", "&7Vamos comer!");
        pt.put("item.cosmetics.miniatures.bonnie.name", "&5Mini Bonnie");
        pt.put("item.cosmetics.miniatures.bonnie.lore", "&7Guitarrista.");
        pt.put("item.cosmetics.miniatures.foxy.name", "&cMini Foxy");
        pt.put("item.cosmetics.miniatures.foxy.lore", "&7Corra!");
        pt.put("item.cosmetics.miniatures.sonic.name", "&bMini Sonic");
        pt.put("item.cosmetics.miniatures.sonic.lore", "&7Muito rápido.");
        pt.put("item.cosmetics.miniatures.brasil.name", "&aMini Brasil");
        pt.put("item.cosmetics.miniatures.brasil.lore", "&7Ordem e Progresso.");

        
        pt.put("item.cosmetics.morphs.mooshroom.name", "&cMooshroom");
        pt.put("item.cosmetics.morphs.mooshroom.lore", "&7Vire uma vaca de cogumelo.");
        pt.put("item.cosmetics.morphs.villager.name", "&6Aldeão");
        pt.put("item.cosmetics.morphs.villager.lore", "&7Hrmmm... trocas?");
        pt.put("item.cosmetics.morphs.wolf.name", "&fLobo");
        pt.put("item.cosmetics.morphs.wolf.lore", "&7Auuu! O rei da matilha.");
        pt.put("item.cosmetics.morphs.ocelot.name", "&eOcelote");
        pt.put("item.cosmetics.morphs.ocelot.lore", "&7Ágil e silencioso.");
        pt.put("item.cosmetics.morphs.bat.name", "&8Morcego");
        pt.put("item.cosmetics.morphs.bat.lore", "&7Criatura da noite.");
        pt.put("item.cosmetics.morphs.pig.name", "&dPorco");
        pt.put("item.cosmetics.morphs.pig.lore", "&7Oinc! Oinc!");
        pt.put("item.cosmetics.morphs.cow.name", "&fVaca");
        pt.put("item.cosmetics.morphs.cow.lore", "&7Muuuu!");
        pt.put("item.cosmetics.morphs.sheep.name", "&fOvelha");
        pt.put("item.cosmetics.morphs.sheep.lore", "&7Mééé!");
        pt.put("item.cosmetics.morphs.chicken.name", "&fGalinha");
        pt.put("item.cosmetics.morphs.chicken.lore", "&7Cócó!");
        pt.put("item.cosmetics.morphs.rabbit.name", "&fCoelho");
        pt.put("item.cosmetics.morphs.rabbit.lore", "&7Pulo rápido.");
        pt.put("item.cosmetics.morphs.zombie.name", "&2Zumbi");
        pt.put("item.cosmetics.morphs.zombie.lore", "&7Cérebroooos!");
        pt.put("item.cosmetics.morphs.skeleton.name", "&fEsqueleto");
        pt.put("item.cosmetics.morphs.skeleton.lore", "&7Ossos secos.");
        pt.put("item.cosmetics.morphs.creeper.name", "&2Creeper");
        pt.put("item.cosmetics.morphs.creeper.lore", "&7Booooom!");
        pt.put("item.cosmetics.morphs.spider.name", "&8Aranha");
        pt.put("item.cosmetics.morphs.spider.lore", "&7Oito pernas.");
        pt.put("item.cosmetics.morphs.enderman.name", "&5Enderman");
        pt.put("item.cosmetics.morphs.enderman.lore", "&7Teletransporte.");

        
        pt.put("item.cosmetics.mounts.walking_horse.name", "&fCavalo de Passeio");
        pt.put("item.cosmetics.mounts.walking_horse.lore", "&7Um cavalo fiel.");
        pt.put("item.cosmetics.mounts.racing_horse.name", "&6Cavalo de Corrida");
        pt.put("item.cosmetics.mounts.racing_horse.lore", "&7Muito veloz.");
        pt.put("item.cosmetics.mounts.donkey.name", "&8Burro");
        pt.put("item.cosmetics.mounts.donkey.lore", "&7Carrega suas coisas.");
        pt.put("item.cosmetics.mounts.mule.name", "&7Mula");
        pt.put("item.cosmetics.mounts.mule.lore", "&7Resistente.");
        pt.put("item.cosmetics.mounts.skeleton_horse.name", "&fCavalo Esqueleto");
        pt.put("item.cosmetics.mounts.skeleton_horse.lore", "&7Montaria fantasmagórica.");
        pt.put("item.cosmetics.mounts.zombie_horse.name", "&2Cavalo Zumbi");
        pt.put("item.cosmetics.mounts.zombie_horse.lore", "&7Morto-vivo em galope.");
        pt.put("item.cosmetics.mounts.pig.name", "&dPorco");
        pt.put("item.cosmetics.mounts.pig.lore", "&7Montaria clássica.");
        pt.put("item.cosmetics.mounts.cow.name", "&fVaca");
        pt.put("item.cosmetics.mounts.cow.lore", "&7Muuu-ntaria.");
        pt.put("item.cosmetics.mounts.mooshroom.name", "&cMooshroom");
        pt.put("item.cosmetics.mounts.mooshroom.lore", "&7Cogumelo em movimento.");
        pt.put("item.cosmetics.mounts.sheep_white.name", "&fOvelha Branca");
        pt.put("item.cosmetics.mounts.sheep_white.lore", "&7Fofinha.");
        pt.put("item.cosmetics.mounts.sheep_pink.name", "&dOvelha Rosa");
        pt.put("item.cosmetics.mounts.sheep_pink.lore", "&7Rara e estilosa.");
        pt.put("item.cosmetics.mounts.wolf.name", "&fLobo");
        pt.put("item.cosmetics.mounts.wolf.lore", "&7Melhor amigo.");
        pt.put("item.cosmetics.mounts.ocelot.name", "&eOcelote");
        pt.put("item.cosmetics.mounts.ocelot.lore", "&7Rápido.");
        pt.put("item.cosmetics.mounts.villager.name", "&6Aldeão");
        pt.put("item.cosmetics.mounts.villager.lore", "&7Hrmmm.");
        pt.put("item.cosmetics.mounts.bat.name", "&8Morcego");
        pt.put("item.cosmetics.mounts.bat.lore", "&7Voo baixo.");
        pt.put("item.cosmetics.mounts.squid.name", "&bLula");
        pt.put("item.cosmetics.mounts.squid.lore", "&7Nada no ar?");
        pt.put("item.cosmetics.mounts.enderman.name", "&5Enderman");
        pt.put("item.cosmetics.mounts.enderman.lore", "&7Teletransporte.");
        pt.put("item.cosmetics.mounts.chicken.name", "&fGalinha");
        pt.put("item.cosmetics.mounts.chicken.lore", "&7Pena leve.");
        pt.put("item.cosmetics.mounts.rabbit.name", "&fCoelho");
        pt.put("item.cosmetics.mounts.rabbit.lore", "&7Pulo alto.");
        pt.put("item.cosmetics.mounts.iron_golem.name", "&7Gole de Ferro");
        pt.put("item.cosmetics.mounts.iron_golem.lore", "&7Força bruta.");
        pt.put("item.cosmetics.mounts.snow_golem.name", "&fGole de Neve");
        pt.put("item.cosmetics.mounts.snow_golem.lore", "&7Frio.");

        
        pt.put("item.cosmetics.pets.horse.name", "&fCavalo");
        pt.put("item.cosmetics.pets.horse.lore", "&7Pequeno pônei.");
        pt.put("item.cosmetics.pets.irongolem.name", "&7Golem de Ferro");
        pt.put("item.cosmetics.pets.irongolem.lore", "&7Mini guardião.");
        pt.put("item.cosmetics.pets.snowgolem.name", "&fGolem de Neve");
        pt.put("item.cosmetics.pets.snowgolem.lore", "&7Mini boneco.");
        pt.put("item.cosmetics.pets.villager.name", "&6Aldeão");
        pt.put("item.cosmetics.pets.villager.lore", "&7Mini hrmm.");
        pt.put("item.cosmetics.pets.mooshroom.name", "&cMooshroom");
        pt.put("item.cosmetics.pets.mooshroom.lore", "&7Mini cogumelo.");
        pt.put("item.cosmetics.pets.wolf.name", "&fLobo");
        pt.put("item.cosmetics.pets.wolf.lore", "&7Filhote.");
        pt.put("item.cosmetics.pets.ocelot.name", "&eOcelote");
        pt.put("item.cosmetics.pets.ocelot.lore", "&7Gatinho.");
        pt.put("item.cosmetics.pets.bat.name", "&8Morcego");
        pt.put("item.cosmetics.pets.bat.lore", "&7Mini voador.");
        pt.put("item.cosmetics.pets.pig.name", "&dPorquinho");
        pt.put("item.cosmetics.pets.pig.lore", "&7Oinc!");
        pt.put("item.cosmetics.pets.cow.name", "&fVaquinha");
        pt.put("item.cosmetics.pets.cow.lore", "&7Muuu!");
        pt.put("item.cosmetics.pets.sheep.name", "&fOvelhinha");
        pt.put("item.cosmetics.pets.sheep.lore", "&7Méé!");
        pt.put("item.cosmetics.pets.chicken.name", "&fPintinho");
        pt.put("item.cosmetics.pets.chicken.lore", "&7Piu piu!");
        pt.put("item.cosmetics.pets.rabbit.name", "&fCoelhinho");
        pt.put("item.cosmetics.pets.rabbit.lore", "&7Pulinho.");
        pt.put("item.cosmetics.pets.skeleton.name", "&fEsqueleto");
        pt.put("item.cosmetics.pets.skeleton.lore", "&7Ossinho.");
        pt.put("item.cosmetics.pets.zombie.name", "&2Zumbizinho");
        pt.put("item.cosmetics.pets.zombie.lore", "&7Mini cérebro.");
        pt.put("item.cosmetics.pets.creeper.name", "&2Creeperzinho");
        pt.put("item.cosmetics.pets.creeper.lore", "&7Mini boom.");
        pt.put("item.cosmetics.pets.enderman.name", "&5Enderman");
        pt.put("item.cosmetics.pets.enderman.lore", "&7Mini end.");
        pt.put("item.cosmetics.pets.squid.name", "&bLula");
        pt.put("item.cosmetics.pets.squid.lore", "&7Mini lula.");
        pt.put("item.cosmetics.pets.guardian.name", "&3Guardião");
        pt.put("item.cosmetics.pets.guardian.lore", "&7Mini peixe.");
        pt.put("item.cosmetics.pets.ghast.name", "&fGhast");
        pt.put("item.cosmetics.pets.ghast.lore", "&7Mini choro.");
        pt.put("item.cosmetics.pets.wither.name", "&8Wither");
        pt.put("item.cosmetics.pets.wither.lore", "&7Mini destruição.");
        pt.put("item.cosmetics.pets.spider.name", "&8Aranha");
        pt.put("item.cosmetics.pets.spider.lore", "&7Mini pernas.");
        pt.put("item.cosmetics.pets.cavespider.name", "&1Aranha de Caverna");
        pt.put("item.cosmetics.pets.cavespider.lore", "&7Mini veneno.");
        pt.put("item.cosmetics.pets.slime.name", "&aSlime");
        pt.put("item.cosmetics.pets.slime.lore", "&7Mini pingo.");
        pt.put("item.cosmetics.pets.magmacube.name", "&cMagma");
        pt.put("item.cosmetics.pets.magmacube.lore", "&7Mini cubo.");
        pt.put("item.cosmetics.pets.witch.name", "&5Bruxa");
        pt.put("item.cosmetics.pets.witch.lore", "&7Mini feitiço.");
        pt.put("item.cosmetics.pets.silverfish.name", "&7Silverfish");
        pt.put("item.cosmetics.pets.silverfish.lore", "&7Mini traça.");
        pt.put("item.cosmetics.pets.endermite.name", "&5Endermite");
        pt.put("item.cosmetics.pets.endermite.lore", "&7Mini mite.");
        pt.put("item.cosmetics.pets.blaze.name", "&6Blaze");
        pt.put("item.cosmetics.pets.blaze.lore", "&7Mini fogo.");
        pt.put("item.cosmetics.pets.pigzombie.name", "&dZombie Pigman");
        pt.put("item.cosmetics.pets.pigzombie.lore", "&7Mini porco zumbi.");
        pt.put("item.cosmetics.pets.giraffe.name", "&eGirafa");
        pt.put("item.cosmetics.pets.giraffe.lore", "&7Pescoço longo.");
        pt.put("item.cosmetics.pets.crocodile.name", "&2Jacaré");
        pt.put("item.cosmetics.pets.crocodile.lore", "&7Cuidado com os dentes.");
        pt.put("item.cosmetics.pets.bee.name", "&6Abelha");
        pt.put("item.cosmetics.pets.bee.lore", "&7Zumbido.");
        pt.put("item.cosmetics.pets.penguin.name", "&fPinguim");
        pt.put("item.cosmetics.pets.penguin.lore", "&7Pinguim fofo.");
        pt.put("item.cosmetics.pets.bb8.name", "&fBB-8");
        pt.put("item.cosmetics.pets.bb8.lore", "&7Droide astromecânico.");
        pt.put("item.cosmetics.pets.mario.name", "&cMario");
        pt.put("item.cosmetics.pets.mario.lore", "&7Super Mario.");
        pt.put("item.cosmetics.pets.camel.name", "&eCamelo");
        pt.put("item.cosmetics.pets.camel.lore", "&7Deserto.");
        pt.put("item.cosmetics.pets.steve.name", "&fSteve");
        pt.put("item.cosmetics.pets.steve.lore", "&7O herói original.");
        pt.put("item.cosmetics.pets.cobra.name", "&2Cobra");
        pt.put("item.cosmetics.pets.cobra.lore", "&7Rastejante.");
        pt.put("item.cosmetics.pets.owl.name", "&fCoruja");
        pt.put("item.cosmetics.pets.owl.lore", "&7Sábia e noturna.");

        
        pt.put("item.cosmetics.gadgets.firework.name", "&cFogos de Artifício");
        pt.put("item.cosmetics.gadgets.firework.lore", "&7Lança fogos coloridos!");

        
        pt.put("item.battlepass.progress.name", "&eProgresso");
        pt.put("item.battlepass.progress.lore1", "&7Nível Atual:");
        pt.put("item.battlepass.progress.lore2", "&7XP:");
        pt.put("item.battlepass.progress.lore3", "&7Progresso:");
        pt.put("item.battlepass.reward.name", "&aRecompensa Nível");
        pt.put("item.battlepass.locked.lore1", "&cBloqueado");
        pt.put("item.battlepass.locked.lore2", "&7Requer Nível");
        pt.put("item.battlepass.viewall.name", "&bVer Todas as Recompensas");
        pt.put("item.battlepass.viewall.lore1", "&7Clique para ver todas");
        pt.put("item.battlepass.viewall.lore2", "&7as recompensas do passe.");

        
        pt.put("item.blockly.query.name", "&eConsulta Rápida");
        pt.put("item.blockly.query.lore", "&7Receba uma dica aleatória.");
        pt.put("item.blockly.diagnos.name", "&bDiagnóstico de Conexão");
        pt.put("item.blockly.diagnos.lore", "&7Verifique seu ping.");
        pt.put("item.blockly.mining.name", "&dMinerar Dados");
        pt.put("item.blockly.mining.lore1", "&7Minere dados para ganhar");
        pt.put("item.blockly.mining.lore2", "&7recompensas (VIPs).");
        pt.put("item.blockly.support.name", "&aSuporte");
        pt.put("item.blockly.support.lore", "&7Link para suporte.");
        pt.put("msg.ai.tip.1", "&eDica: Use /party para jogar com amigos!");
        pt.put("msg.ai.tip.2", "&eDica: VIPs ganham mais coins!");
        pt.put("msg.ai.tip.3", "&eDica: Explore o lobby para achar segredos.");
        pt.put("msg.ai.tip.4", "&eDica: Use o navegador para mudar de servidor.");
        pt.put("msg.ai.tip.5", "&eDica: Ative o 2FA para mais segurança.");
        pt.put("msg.ai.tip.6", "&eDica: Reporte bugs em nosso site.");
        pt.put("msg.ai.analyzing", "&a&lBlockly &8» &eAnalisando sua conexão...");
        pt.put("msg.ai.analysis.done", "&a&lBlockly &8» &eAnálise completa! Seu ping estimado é: &b%ping%ms");
        pt.put("msg.ai.mining.start", "&a&lBlockly &8» &eIniciando mineração de dados...");
        pt.put("msg.ai.success", "&a&lBlockly &8» &eMineração concluída! Recompensas creditadas.");
        pt.put("msg.ai.fail", "&a&lBlockly &8» &cErro na mineração. Apenas CEO pode minerar dados profundos.");
        pt.put("msg.support", "&a&lBlockly &8» &eAcesse: &nwww.blockrealm.com/suporte");

        
        pt.put("msg.command.unknown", "&6&lBlockly &8» &cComando desconhecido ou bloqueado.");
        pt.put("menu.achievement.title", "Conquistas - Página ");

        
        pt.put("msg.gadget.cooldown", "&6&lBlockly &8» &cAguarde %time%s para usar este gadget novamente!");
        pt.put("msg.gadget.trampoline.created", "&6&lBlockly &8» &aTrampolim criado! Pule para voar!");
        pt.put("msg.gadget.discostand.spawned", "&6&lBlockly &8» &eSuporte de Disco invocado!");
        pt.put("msg.gadget.fencingstand.spawned", "&6&lBlockly &8» &eSuporte de Esgrima invocado!");
        pt.put("msg.gadget.flowerpatch.spawned", "&6&lBlockly &8» &eJardim de flores plantado!");
        pt.put("msg.gadget.miniparkour.spawned", "&6&lBlockly &8» &eMini Parkour gerado!");

        
        pt.put("item.cosmetics.gadgets.tnt.name", "&cTNT Explosiva");
        pt.put("item.cosmetics.gadgets.tnt.lore", "&7Lance uma TNT que explode!");
        pt.put("item.cosmetics.gadgets.poopbomb.name", "&6Bomba de Cocô");
        pt.put("item.cosmetics.gadgets.poopbomb.lore", "&7Eca! Uma bomba fedorenta.");
        pt.put("item.cosmetics.gadgets.trampoline.name", "&aTrampolim Portátil");
        pt.put("item.cosmetics.gadgets.trampoline.lore", "&7Crie um trampolim onde quiser!");
        pt.put("item.cosmetics.gadgets.threeplayerball.name", "&bBola de 3 Jogadores");
        pt.put("item.cosmetics.gadgets.threeplayerball.lore", "&7Brinque de bola com clones!");
        pt.put("item.cosmetics.gadgets.flowerpatch.name", "&eTapete de Flores");
        pt.put("item.cosmetics.gadgets.flowerpatch.lore", "&7Faça flores crescerem.");
        pt.put("item.cosmetics.gadgets.discostand.name", "&dSuporte Dançarino");
        pt.put("item.cosmetics.gadgets.discostand.lore", "&7Um suporte de armadura que dança!");
        pt.put("item.cosmetics.gadgets.fencingstand.name", "&fSuporte Esgrimista");
        pt.put("item.cosmetics.gadgets.fencingstand.lore", "&7Treine sua esgrima!");
        pt.put("item.cosmetics.gadgets.miniparkour.name", "&6Mini Parkour");
        pt.put("item.cosmetics.gadgets.miniparkour.lore", "&7Um desafio rápido de pulos.");
        pt.put("item.cosmetics.gadgets.minirocket.name", "&cFoguete de Bolso");
        pt.put("item.cosmetics.gadgets.minirocket.lore", "&7Lance um pequeno foguete!");
        pt.put("item.cosmetics.gadgets.meteorshower.name", "&cChuva de Meteoros");
        pt.put("item.cosmetics.gadgets.meteorshower.lore", "&7Invoque o caos do céu!");
        pt.put("item.cosmetics.gadgets.blocktornado.name", "&8Tornado de Blocos");
        pt.put("item.cosmetics.gadgets.blocktornado.lore", "&7Um redemoinho ao seu redor.");
        pt.put("item.cosmetics.gadgets.illusoryclone.name", "&5Clone Ilusório");
        pt.put("item.cosmetics.gadgets.illusoryclone.lore", "&7Crie uma cópia de você mesmo!");
        pt.put("item.cosmetics.gadgets.constellation.name", "&bConstelação Viva");
        pt.put("item.cosmetics.gadgets.constellation.lore", "&7Estrelas que te seguem.");
        pt.put("item.cosmetics.gadgets.floatingthrone.name", "&6Trono Flutuante");
        pt.put("item.cosmetics.gadgets.floatingthrone.lore", "&7Sente-se como um rei!");
        pt.put("item.cosmetics.gadgets.cosmicportal.name", "&1Portal Cósmico");
        pt.put("item.cosmetics.gadgets.cosmicportal.lore", "&7Um portal para outra dimensão.");
        pt.put("item.cosmetics.gadgets.floatingcompanion.name", "&fCompanheiro Robô");
        pt.put("item.cosmetics.gadgets.floatingcompanion.lore", "&7Um pequeno drone amigo.");
        pt.put("item.cosmetics.gadgets.floatingcrown.name", "&eCoroa Flutuante");
        pt.put("item.cosmetics.gadgets.floatingcrown.lore", "&7Uma coroa que levita.");
        pt.put("item.cosmetics.gadgets.graveyardrising.name", "&8Cemitério Maldito");
        pt.put("item.cosmetics.gadgets.graveyardrising.lore", "&7Os mortos se levantam!");

        pt.put("item.page.previous.name", "&ePágina Anterior");
        pt.put("item.page.next.name", "&ePróxima Página");
        pt.put("item.close.name", "&cFechar");
        pt.put("item.back.to_profile.name", "&cVoltar ao Perfil");
        pt.put("item.achievement.stats.name", "&6Suas Estatísticas");

        pt.put("msg.emote.used", "&eVocê usou o emote: &f%emote%");
        pt.put("msg.achievement.unlocked", "&a&lCONQUISTA DESBLOQUEADA");
        pt.put("word.unlocked", "&aDesbloqueado");
        pt.put("word.locked", "&cBloqueado");
        pt.put("word.reward", "&7Recompensa");
        pt.put("word.progress", "&7Progresso");

        pt.put("item.favorites.none.lore1", "&7Adicione favoritos no");
        pt.put("item.favorites.none.lore2", "&7Seletor de Servidores (Botão Direito).");

        
        pt.put("item.cosmetics.gadgets.snowgun.name", "&fArma de Neve");
        pt.put("item.cosmetics.gadgets.snowgun.lore", "&7Atire bolas de neve!");
        pt.put("item.cosmetics.gadgets.grapplinghook.name", "&7Gancho");
        pt.put("item.cosmetics.gadgets.grapplinghook.lore", "&7Escale paredes!");
        pt.put("item.cosmetics.gadgets.firework.name", "&cFogos de Artifício");
        pt.put("item.cosmetics.gadgets.firework.lore", "&7Celebração!");
        pt.put("item.cosmetics.gadgets.poopbomb.name", "&6Bomba de Cocô");
        pt.put("item.cosmetics.gadgets.poopbomb.lore", "&7Eca, que cheiro!");
        pt.put("item.cosmetics.gadgets.tnt.name", "&cTNT");
        pt.put("item.cosmetics.gadgets.tnt.lore", "&7Cuidado, vai explodir!");
        pt.put("item.cosmetics.gadgets.trampoline.name", "&aTrampolim");
        pt.put("item.cosmetics.gadgets.trampoline.lore", "&7Pule alto!");
        pt.put("item.cosmetics.gadgets.threeplayerball.name", "&bBola Tripla");
        pt.put("item.cosmetics.gadgets.threeplayerball.lore", "&7Jogue com amigos.");
        pt.put("item.cosmetics.gadgets.flowerpatch.name", "&dJardim");
        pt.put("item.cosmetics.gadgets.flowerpatch.lore", "&7Flores por onde passa.");
        pt.put("item.cosmetics.gadgets.discostand.name", "&5Discoteca");
        pt.put("item.cosmetics.gadgets.discostand.lore", "&7Festa!");
        pt.put("item.cosmetics.gadgets.fencingstand.name", "&fEsgrima");
        pt.put("item.cosmetics.gadgets.fencingstand.lore", "&7Em guarda!");
        pt.put("item.cosmetics.gadgets.miniparkour.name", "&6Mini Parkour");
        pt.put("item.cosmetics.gadgets.miniparkour.lore", "&7Desafio rápido.");
        pt.put("item.cosmetics.gadgets.minirocket.name", "&cFoguete");
        pt.put("item.cosmetics.gadgets.minirocket.lore", "&7Voe para o espaço.");
        pt.put("item.cosmetics.gadgets.meteorshower.name", "&4Chuva de Meteoros");
        pt.put("item.cosmetics.gadgets.meteorshower.lore", "&7Apocalipse.");
        pt.put("item.cosmetics.gadgets.blocktornado.name", "&8Tornado");
        pt.put("item.cosmetics.gadgets.blocktornado.lore", "&7Gire, gire!");
        pt.put("item.cosmetics.gadgets.illusoryclone.name", "&5Clone");
        pt.put("item.cosmetics.gadgets.illusoryclone.lore", "&7Sua cópia.");
        pt.put("item.cosmetics.gadgets.constellation.name", "&bConstelação");
        pt.put("item.cosmetics.gadgets.constellation.lore", "&7Estrelas.");
        pt.put("item.cosmetics.gadgets.floatingthrone.name", "&6Trono");
        pt.put("item.cosmetics.gadgets.floatingthrone.lore", "&7Realeza.");
        pt.put("item.cosmetics.gadgets.cosmicportal.name", "&5Portal Cósmico");
        pt.put("item.cosmetics.gadgets.cosmicportal.lore", "&7Outra dimensão.");
        pt.put("item.cosmetics.gadgets.floatingcompanion.name", "&fRobô Companheiro");
        pt.put("item.cosmetics.gadgets.floatingcompanion.lore", "&7Bip Bop.");
        pt.put("item.cosmetics.gadgets.floatingcrown.name", "&eCoroa Flutuante");
        pt.put("item.cosmetics.gadgets.floatingcrown.lore", "&7Majestade.");
        pt.put("item.cosmetics.gadgets.graveyardrising.name", "&8Cemitério");
        pt.put("item.cosmetics.gadgets.graveyardrising.lore", "&7Mortos vivos.");

        
        pt.put("item.cosmetics.pets.giraffe.name", "&eGirafa");
        pt.put("item.cosmetics.pets.giraffe.lore", "&7Pescoço longo.");
        pt.put("item.cosmetics.pets.crocodile.name", "&2Crocodilo");
        pt.put("item.cosmetics.pets.crocodile.lore", "&7Dentes afiados.");
        pt.put("item.cosmetics.pets.bee.name", "&eAbelha");
        pt.put("item.cosmetics.pets.bee.lore", "&7ZzZzZ.");
        pt.put("item.cosmetics.pets.penguin.name", "&fPinguim");
        pt.put("item.cosmetics.pets.penguin.lore", "&7Gelo e peixe.");
        pt.put("item.cosmetics.pets.bb8.name", "&fBB-8");
        pt.put("item.cosmetics.pets.bb8.lore", "&7Droid rolante.");
        pt.put("item.cosmetics.pets.mario.name", "&cMario");
        pt.put("item.cosmetics.pets.mario.lore", "&7Mama mia!");
        pt.put("item.cosmetics.pets.camel.name", "&6Camelo");
        pt.put("item.cosmetics.pets.camel.lore", "&7Navio do deserto.");
        pt.put("item.cosmetics.pets.steve.name", "&bSteve");
        pt.put("item.cosmetics.pets.steve.lore", "&7O original.");
        pt.put("item.cosmetics.pets.cobra.name", "&2Cobra");
        pt.put("item.cosmetics.pets.cobra.lore", "&7Ssss.");
        pt.put("item.cosmetics.pets.owl.name", "&fCoruja");
        pt.put("item.cosmetics.pets.owl.lore", "&7Sabedoria noturna.");

        languages.put("pt_BR", pt);

        
        Map<String, String> en = new HashMap<>();
        en.put("msg.cmd.party.usage", "&6&lBlockly &8» &eUse: &f/party {invite, accept, deny} ...");
        en.put("msg.cmd.party.usage.invite", "&6&lBlockly &8» &eUse: &f/party invite <name>");
        en.put("msg.cmd.party.not_found", "&6&lBlockly &8» &cPlayer not found.");
        en.put("msg.cmd.party.usage.accept", "&6&lBlockly &8» &eUse: &f/party accept <name>");
        en.put("msg.cmd.party.usage.deny", "&6&lBlockly &8» &eUse: &f/party deny <name>");
        en.put("msg.cmd.party.unknown", "&6&lBlockly &8» &eUnknown command.");

        
        en.put("scoreboard.title", "&6&lBLOCK REALM");
        en.put("scoreboard.rank", "&fRank: ");
        en.put("scoreboard.coins", "&fCoins: &e");
        en.put("scoreboard.lobby", "&fLobby: &a#1");
        en.put("scoreboard.players", "&fPlayers: &b");

        
        en.put("menu.selector.title", "Game Selector");
        en.put("menu.profile.title", "My Profile");
        en.put("menu.favorites.title", "Favorites");
        en.put("menu.cosmetics.title", "Cosmetics");
        en.put("menu.battlepass.title", "Battle Pass");
        en.put("menu.preferences.title", "Preferences");
        en.put("menu.language.title", "Language");
        en.put("menu.blockly.title", "Blockly AI");
        en.put("menu.achievement.title", "Achievements - Page ");

        
        en.put("item.hotbar.selector.name", "&aGame Selector");
        en.put("item.hotbar.selector.lore", "&7Click to choose a game!");
        en.put("item.hotbar.profile.name", "&aMy Profile");
        en.put("item.hotbar.profile.lore", "&7Click to see stats and options.");
        en.put("item.hotbar.cosmetics.name", "&aCosmetics");
        en.put("item.hotbar.cosmetics.lore", "&7Personalize your look!");
        en.put("item.hotbar.blockly.name", "&6Blockly AI");
        en.put("item.hotbar.blockly.lore", "&7Your smart assistant.");

        
        en.put("msg.connect", "&6&lBlockly &8» &eConnecting to &f%game%&e...");
        en.put("msg.visibility.all", "&6&lBlockly &8» &aYou can now see all players!");
        en.put("msg.visibility.friends", "&6&lBlockly &8» &aYou can now see only friends!");
        en.put("msg.visibility.none", "&6&lBlockly &8» &cAll players are now hidden!");
        en.put("msg.language.updated", "&6&lBlockly &8» &aLanguage updated successfully!");
        en.put("msg.welcome.line1", "&6&lBlockly &8» &eHello, &f%player%&e! Welcome to our server.");
        en.put("msg.welcome.line2", "&6&lBlockly &8» &eExplore our minigames and have fun!");
        en.put("msg.join.vip", "&8[&a+&8] %prefix%%player% &ejoined the lobby!");

        en.put("msg.gadget.cooldown", "&6&lBlockly &8» &cWait %time%s to use this gadget again!");

        
        for (Map.Entry<String, String> entry : pt.entrySet()) {
            en.putIfAbsent(entry.getKey(), entry.getValue());
        }

        languages.put("en_US", en);

        
        en.put("menu.rewards.title", "BP Rewards");
        en.put("menu.friend.list.title", "Friends");
        en.put("menu.friend.requests.title", "Friend Requests");
        en.put("menu.cosmetics.hats.title", "Hats");
        en.put("menu.cosmetics.clothes.title", "Clothes");
        en.put("menu.cosmetics.capes.title", "Capes");
        en.put("menu.cosmetics.medals.title", "Medals");
        en.put("menu.cosmetics.particles.title", "Particles");
        en.put("menu.cosmetics.emotes.title", "Emotes");
        en.put("menu.cosmetics.gadgets.title", "Gadgets");
        en.put("menu.cosmetics.pets.title", "Pets");
        en.put("menu.cosmetics.mounts.title", "Mounts");
        en.put("menu.cosmetics.morphs.title", "Morphs");
        en.put("menu.cosmetics.miniatures.title", "Miniatures");
        en.put("menu.pet.selection.title", "Pet Selection");
        en.put("menu.cosmetics.companions.title", "Companions");

        en.put("item.profile.head.name", "&aPlayer Info");
        en.put("item.profile.stats.rank", "&7Rank: %rank%");
        en.put("item.profile.stats.lastlogin", "&7Last Login: &f%date%");
        en.put("item.profile.stats.firstlogin", "&7First Login: &f%date%");

        en.put("item.social.friends.name", "&bFriends");
        en.put("item.social.friends.lore", "&7Manage your friends list.");
        en.put("item.social.party.name", "&dParty");
        en.put("item.social.party.lore", "&7Play with your friends.");
        en.put("item.social.clan.name", "&6Clan");
        en.put("item.social.clan.lore", "&7Manage your clan.");
        en.put("item.social.achievements.name", "&eAchievements");
        en.put("item.social.achievements.lore", "&7View your achievements.");

        en.put("item.stats.battlepass.name", "&6Battle Pass");
        en.put("item.stats.battlepass.lore", "&7View your progress and rewards.");
        en.put("item.settings.preferences.name", "&cPreferences");
        en.put("item.settings.preferences.lore", "&7Configure your experience.");
        en.put("item.settings.language.name", "&eLanguage");
        en.put("item.language.pt_br.name", "&aPortuguese (Brazil)");
        en.put("item.language.en_us.name", "&aEnglish (US)");
        en.put("item.language.es_es.name", "&aSpanish");

        en.put("item.prefs.tell.name", "&ePrivate Messages");
        en.put("item.prefs.tell.lore1", "&7Toggle private");
        en.put("item.prefs.tell.lore2", "&7message reception.");
        en.put("item.prefs.partyrequest.name", "&dParty Requests");
        en.put("item.prefs.friendrequest.name", "&bFriend Requests");
        en.put("item.prefs.blood.name", "&cBlood Effect");
        en.put("item.prefs.autoplay.name", "&aAuto-Play");
        en.put("item.prefs.music.name", "&dMusic");

        en.put("item.prefs.vis.all.name", "&aAll Visible");
        en.put("item.prefs.vis.all.lore", "&7See all players.");
        en.put("item.prefs.vis.friends.name", "&5Friends Only");
        en.put("item.prefs.vis.friends.lore", "&7See only friends and staff.");
        en.put("item.prefs.vis.none.name", "&8None Visible");
        en.put("item.prefs.vis.none.lore", "&7Hide all players.");

        en.put("item.hotbar.visibility.lime.name", "&fPlayers: &aVisible");
        en.put("item.hotbar.visibility.purple.name", "&fPlayers: &5Friends");
        en.put("item.hotbar.visibility.gray.name", "&fPlayers: &cHidden");

        en.put("item.cosmetics.exclusive", "&cExclusive for &f%rank% &cor higher.");
        en.put("lore.click_toggle", "&eClick to toggle.");
        en.put("lore.click_select", "&eClick to select.");
        en.put("lore.selected", "&aSelected!");
        en.put("word.active", "&aEnabled");
        en.put("word.disabled", "&cDisabled");
        en.put("word.member", "&7Member");

        en.put("item.page.previous.name", "&ePrevious Page");
        en.put("item.page.next.name", "&eNext Page");
        en.put("item.close.name", "&cClose");
        en.put("item.back.to_profile.name", "&cBack to Profile");
        en.put("item.achievement.stats.name", "&6Your Statistics");

        en.put("msg.emote.used", "&eYou used the emote: &f%emote%");
        en.put("msg.achievement.unlocked", "&a&lACHIEVEMENT UNLOCKED");
        en.put("word.unlocked", "&aUnlocked");
        en.put("word.locked", "&cLocked");
        en.put("word.reward", "&7Reward");
        en.put("word.progress", "&7Progress");

        en.put("item.favorites.none.lore1", "&7Add favorites in the");
        en.put("item.favorites.none.lore2", "&7Server Selector (Right Click).");
        en.put("item.barrier.none.name", "&cNo favorites");
        en.put("lore.click_play_action", "&eClick to play!");
        en.put("lore.click_remove", "&cClick to remove from favorites.");
        en.put("item.back.to_battlepass.lore", "&7Back to Battle Pass.");

        
        en.put("lore.status.online", "&eStatus: &aOnline");
        en.put("lore.status.offline", "&eStatus: &cOffline");
        en.put("lore.click_manage", "&eClick to manage.");
        en.put("item.friend.requests.name", "&eFriend Requests");
        en.put("msg.friend.requests.none", "&7You have no pending requests.");
        en.put("msg.friend.requests.count", "&aYou have &e%count% &arequests!");
        en.put("lore.left_accept", "&aLeft Click: &fAccept");
        en.put("lore.right_deny", "&cRight Click: &fDeny");
        en.put("item.friend.remove.name", "&cRemove Friend");

        
        en.put("msg.party.already_in_party", "&6&lBlockly &8» &cYou are already in a party.");
        en.put("msg.party.not_in_party", "&cYou are not in a party.");
        en.put("msg.party.created", "&6&lBlockly &8» &aParty created successfully!");
        en.put("msg.party.invite.self", "&6&lBlockly &8» &cYou cannot invite yourself.");
        en.put("msg.party.target_already_in_party", "&6&lBlockly &8» &cThis player is already in a party.");
        en.put("msg.party.only_leader_invite", "&6&lBlockly &8» &cOnly the leader can invite.");
        en.put("msg.party.invite.expired_target", "&6&lBlockly &8» &eInvite from %leader% expired.");
        en.put("msg.party.invite.expired_sender", "&6&lBlockly &8» &eInvite to %target% expired.");
        en.put("msg.party.invite.sent", "&6&lBlockly &8» &aInvite sent to %target%.");
        en.put("msg.party.invite.received", "&6&lBlockly &8» &e%leader% invited you to the party. ");
        en.put("msg.party.invite.none", "&6&lBlockly &8» &cYou have no pending invites.");
        en.put("msg.party.leader_offline", "&6&lBlockly &8» &cThe party leader is offline.");
        en.put("msg.party.disbanded_or_null", "&6&lBlockly &8» &cThe party no longer exists.");
        en.put("msg.party.joined", "&6&lBlockly &8» &aYou joined %leader%'s party.");
        en.put("msg.party.member_joined", "&6&lBlockly &8» &a%player% joined the party.");
        en.put("msg.party.invite.denied", "&6&lBlockly &8» &cInvite denied.");
        en.put("msg.party.invite.denied_sender", "&6&lBlockly &8» &c%player% denied your invite.");
        en.put("msg.party.left", "&6&lBlockly &8» &eYou left the party.");
        en.put("msg.party.member_left", "&6&lBlockly &8» &e%player% left the party.");
        en.put("msg.party.disbanded", "&6&lBlockly &8» &cThe party was disbanded.");
        en.put("msg.party.privacy_changed", "&6&lBlockly &8» &eThe party is now %status%&e.");
        en.put("msg.party.disabled", "&cThis player has disabled party requests.");
        en.put("msg.party.disabled_self", "&cYou have disabled party requests.");
        en.put("msg.party.not_public", "&6&lBlockly &8» &cThe party is not public.");
        en.put("msg.party.already_in_this_party", "&6&lBlockly &8» &cYou are already in this party.");
        en.put("msg.party.joined_public", "&6&lBlockly &8» &aYou joined %leader%'s public party.");
        en.put("msg.party.member_joined_public", "&6&lBlockly &8» &a%player% joined via public list.");
        en.put("msg.party.not_leader", "&6&lBlockly &8» &cYou are not the party leader.");
        en.put("msg.party.promote_self", "&6&lBlockly &8» &cYou cannot promote yourself!");
        en.put("msg.party.member_not_found", "&6&lBlockly &8» &cMember not found in your party.");
        en.put("msg.party.promoted_sender", "&6&lBlockly &8» &aYou promoted %player% to leader.");
        en.put("msg.party.promoted_target", "&6&lBlockly &8» &aYou have been promoted to party leader!");
        en.put("msg.party.kick_self", "&6&lBlockly &8» &cYou cannot kick yourself.");
        en.put("msg.party.kicked_sender", "&6&lBlockly &8» &aYou removed %player% from the party.");
        en.put("msg.party.kicked_target", "&6&lBlockly &8» &cYou were removed from the party by %leader%.");
        en.put("msg.party.kicked_broadcast", "&6&lBlockly &8» &e%player% was removed from the party.");
        en.put("msg.party.only_leader_start", "&6&lBlockly &8» &cOnly the leader can start custom matches.");

        en.put("item.party.create.name", "&aCreate Party");
        en.put("item.party.create.lore", "&7Click to create your party.");
        en.put("item.party.search.name", "&eSearch Public Party");
        en.put("item.party.search.lore", "&7Find players to play with.");
        en.put("item.party.toggle.public", "Public Party (Click to Close)");
        en.put("item.party.toggle.private", "Private Party (Click to Open)");
        en.put("item.party.members.name", "Member List");
        en.put("item.party.members.lore", "See who is in your party.");
        en.put("item.party.public.name", "%leader%'s Party");
        en.put("item.party.public.unknown", "Unknown Party");
        en.put("lore.party.members_count", "Members: ");
        en.put("lore.party.click_join", "Click to join!");
        en.put("lore.party.leader", "Party Leader");
        en.put("lore.party.member", "Member");
        en.put("lore.party.promote", "&eRight Click to promote to Leader.");
        en.put("lore.party.kick", "&eLeft Click to kick from Party.");
        en.put("word.unknown", "Unknown");
        en.put("item.party.invite.name", "&eInvite Player");
        en.put("item.party.match.name", "&6Create Custom Match");
        en.put("item.party.disband.name", "&cDisband Party");
        en.put("item.party.leave.name", "&cLeave Party");

        
        en.put("game.skywars.name", "&eSkyWars");
        en.put("game.skywars.lore1", "&7Battle on floating islands!");
        en.put("game.skywars.lore2", "&7Solo and Doubles.");
        en.put("game.bedwars.name", "&cBedWars");
        en.put("game.bedwars.lore1", "&7Protect your bed and");
        en.put("game.bedwars.lore2", "&7destroy the enemy's!");
        en.put("game.partygames.name", "&dParty Games");
        en.put("game.partygames.lore1", "&7Quick and fun minigames");
        en.put("game.partygames.lore2", "&7to play with friends!");
        en.put("game.galaxywars.name", "&bGalaxy Wars");
        en.put("game.galaxywars.lore1", "&7Space warfare with");
        en.put("game.galaxywars.lore2", "&7laser guns and");
        en.put("game.galaxywars.lore3", "&7lightsabers!");
        en.put("game.skywars.start_lore", "&7Click to start a SkyWars match.");
        en.put("game.bedwars.start_lore", "&7Click to start a BedWars match.");
        en.put("game.hg.name", "&6Hunger Games");
        en.put("game.hg.start_lore", "&7Click to start a Hunger Games match.");

        en.put("lore.click_play", "&eLeft Click to play!");
        en.put("lore.right_click_favorite", "&6Right Click to favorite!");
        en.put("lore.click_view", "&eClick to view.");
        en.put("lore.click_consult", "&eClick to consult.");
        en.put("lore.click_start", "&eClick to start.");
        en.put("lore.click_mine", "&eClick to mine.");
        en.put("lore.click_link", "&eClick to open link.");
        en.put("msg.favorite.added", "&6&lBlockly &8» &a%game% &eadded to favorites!");
        en.put("msg.favorite.removed", "&6&lBlockly &8» &c%game% &eremoved from favorites!");

        
        en.put("item.remove.name", "&cRemove Cosmetic");
        en.put("item.remove.lore", "&7Click to remove your current cosmetic.");
        en.put("item.back.name", "&cBack");
        en.put("item.back.lore", "&7Click to go back.");
        en.put("item.back.to_profile.name", "&cBack to Profile");
        en.put("item.back.to_profile.lore", "&7Click to return to your profile.");
        en.put("lore.selected", "&aSelected!");

        
        en.put("item.cosmetics.hats.name", "&eHats");
        en.put("item.cosmetics.hats.lore", "&7Fun hats for your head!");
        en.put("item.cosmetics.clothes.name", "&6Clothes");
        en.put("item.cosmetics.clothes.lore", "&7Stylish outfits!");
        en.put("item.cosmetics.capes.name", "&bCapes");
        en.put("item.cosmetics.capes.lore", "&7Fly with elegance!");
        en.put("item.cosmetics.medals.name", "&6Medals");
        en.put("item.cosmetics.medals.lore", "&7Show off your achievements!");
        en.put("item.cosmetics.particles.name", "&dParticles");
        en.put("item.cosmetics.particles.lore", "&7Shine wherever you go!");
        en.put("item.cosmetics.emotes.name", "&eEmotes");
        en.put("item.cosmetics.emotes.lore", "&7Express yourself!");
        en.put("item.cosmetics.gadgets.name", "&cGadgets");
        en.put("item.cosmetics.gadgets.lore", "&7Fun toys to play with!");
        en.put("item.cosmetics.pets.name", "&bPets");
        en.put("item.cosmetics.pets.lore", "&7Adopt a companion!");
        en.put("item.cosmetics.mounts.name", "&6Mounts");
        en.put("item.cosmetics.mounts.lore", "&7Travel in style!");
        en.put("item.cosmetics.morphs.name", "&dMorphs");
        en.put("item.cosmetics.morphs.lore", "&7Transform yourself!");
        en.put("item.cosmetics.miniatures.name", "&aMiniatures");
        en.put("item.cosmetics.miniatures.lore", "&7Tiny friends!");

        
        en.put("item.cosmetics.pets.owl.name", "&fOwl");
        en.put("item.cosmetics.pets.owl.lore", "&7Wise and nocturnal.");

        en.put("msg.ai.analyzing", "&6&lBlockly &8» &eAnalyzing connection...");
        en.put("msg.ai.analysis.done", "&6&lBlockly &8» &eYour ping is &f%ping%ms&e.");
        en.put("msg.ai.mining.start", "&6&lBlockly &8» &eStarting data mining...");
        en.put("msg.ai.success", "&6&lBlockly &8» &aMining successful!");
        en.put("msg.ai.fail", "&6&lBlockly &8» &cOnly CEO can mine data.");
        en.put("msg.support", "&6&lBlockly &8» &eVisit our site for support: &b%site%");

        en.put("msg.ai.tip.1", "Use /party to play with friends!");
        en.put("msg.ai.tip.2", "Complete the Battle Pass for exclusive rewards!");
        en.put("msg.ai.tip.3", "Participate in events for double coins!");
        en.put("msg.ai.tip.4", "Respect all players and have fun!");
        en.put("msg.ai.tip.5", "Report bugs in our Discord.");
        en.put("msg.ai.tip.6", "Use your cosmetics to stand out!");

        
        for (Map.Entry<String, String> entry : pt.entrySet()) {
            en.putIfAbsent(entry.getKey(), entry.getValue());
        }

        languages.put("en_US", en);

        
        Map<String, String> es = new HashMap<>();
        es.put("msg.language.updated", "&6&lBlockly &8» &a¡Idioma actualizado con éxito!");
        es.put("msg.connect", "&6&lBlockly &8» &eConectando a &f%game%&e...");
        es.put("msg.visibility.all", "&6&lBlockly &8» &a¡Ahora puedes ver a todos los jugadores!");
        es.put("msg.visibility.friends", "&6&lBlockly &8» &a¡Ahora solo ves a tus amigos!");
        es.put("msg.visibility.none", "&6&lBlockly &8» &c¡Todos los jugadores han sido ocultados!");
        es.put("msg.favorite.added", "&6&lBlockly &8» &a%game% &eañadido a favoritos!");
        es.put("msg.favorite.removed", "&6&lBlockly &8» &c%game% &eeliminado de favoritos!");

        
        es.put("scoreboard.title", "&6&lBLOCK REALM");
        es.put("scoreboard.rank", "&fRango: ");
        es.put("scoreboard.coins", "&fMonedas: &e");
        es.put("scoreboard.lobby", "&fLobby: &a#1");
        es.put("scoreboard.players", "&fJugadores: &b");

        
        es.put("menu.selector.title", "Selector de Juegos");
        es.put("menu.profile.title", "Mi Perfil");
        es.put("menu.favorites.title", "Favoritos");
        es.put("item.favorites.none.lore1", "&7Aún no has añadido");
        es.put("item.favorites.none.lore2", "&7ningún juego a favoritos.");
        es.put("item.barrier.none.name", "&cSin favoritos");
        es.put("lore.click_play_action", "&e¡Clic para jugar!");
        es.put("lore.click_remove", "&cClic para eliminar de favoritos.");
        es.put("item.back.to_battlepass.lore", "&7Volver al Pase de Batalla.");

        
        es.put("lore.status.online", "&eEstado: &aConectado");
        es.put("lore.status.offline", "&eEstado: &cDesconectado");
        es.put("lore.click_manage", "&eClic para gestionar.");
        es.put("item.friend.requests.name", "&eSolicitudes de Amistad");
        es.put("msg.friend.requests.none", "&7No tienes solicitudes pendientes.");
        es.put("msg.friend.requests.count", "&a¡Tienes &e%count% &asolicitudes!");
        es.put("lore.left_accept", "&aClic Izquierdo: &fAceptar");
        es.put("lore.right_deny", "&cClic Derecho: &fRechazar");
        es.put("item.friend.remove.name", "&cEliminar Amigo");

        
        es.put("msg.party.already_in_party", "&6&lBlockly &8» &cYa estás en una party.");
        es.put("msg.party.not_in_party", "&cNo estás en una party.");
        es.put("msg.party.created", "&6&lBlockly &8» &a¡Party creada con éxito!");
        es.put("msg.party.invite.self", "&6&lBlockly &8» &cNo puedes invitarte a ti mismo.");
        es.put("msg.party.target_already_in_party", "&6&lBlockly &8» &cEste jugador ya está en una party.");
        es.put("msg.party.only_leader_invite", "&6&lBlockly &8» &cSolo el líder puede invitar.");
        es.put("msg.party.invite.expired_target", "&6&lBlockly &8» &eLa invitación de %leader% ha expirado.");
        es.put("msg.party.invite.expired_sender", "&6&lBlockly &8» &eLa invitación para %target% ha expirado.");
        es.put("msg.party.invite.sent", "&6&lBlockly &8» &aInvitación enviada a %target%.");
        es.put("msg.party.invite.received", "&6&lBlockly &8» &e%leader% te ha invitado a la party. ");
        es.put("msg.party.invite.none", "&6&lBlockly &8» &cNo tienes invitaciones pendientes.");
        es.put("msg.party.leader_offline", "&6&lBlockly &8» &cEl líder de la party está desconectado.");
        es.put("msg.party.disbanded_or_null", "&6&lBlockly &8» &cLa party ya no existe.");
        es.put("msg.party.joined", "&6&lBlockly &8» &aHas entrado a la party de %leader%.");
        es.put("msg.party.member_joined", "&6&lBlockly &8» &a%player% ha entrado a la party.");
        es.put("msg.party.invite.denied", "&6&lBlockly &8» &cInvitación rechazada.");
        es.put("msg.party.invite.denied_sender", "&6&lBlockly &8» &c%player% ha rechazado tu invitación.");
        es.put("msg.party.left", "&6&lBlockly &8» &eHas salido de la party.");
        es.put("msg.party.member_left", "&6&lBlockly &8» &e%player% ha salido de la party.");
        es.put("msg.party.disbanded", "&6&lBlockly &8» &cLa party ha sido disuelta.");

        es.put("msg.party.privacy_changed", "&6&lBlockly &8» &eLa party ahora es %status%&e.");
        es.put("msg.party.disabled", "&cEste jugador ha desactivado las solicitudes de party.");
        es.put("msg.party.disabled_self", "&cHas desactivado las solicitudes de party.");
        es.put("msg.party.not_public", "&6&lBlockly &8» &cLa party no es pública.");
        es.put("msg.party.already_in_this_party", "&6&lBlockly &8» &cYa estás en esta party.");
        es.put("msg.party.joined_public", "&6&lBlockly &8» &aHas entrado a la party pública de %leader%.");
        es.put("msg.party.member_joined_public", "&6&lBlockly &8» &a%player% entró vía lista pública.");
        es.put("msg.party.not_leader", "&6&lBlockly &8» &cNo eres el líder de la party.");
        es.put("msg.party.promote_self", "&6&lBlockly &8» &c¡No puedes promocionarte a ti mismo!");
        es.put("msg.party.member_not_found", "&6&lBlockly &8» &cMiembro no encontrado.");
        es.put("msg.party.promoted_sender", "&6&lBlockly &8» &aHas promovido a %player% a líder.");
        es.put("msg.party.promoted_target", "&6&lBlockly &8» &a¡Has sido promovido a líder de la party!");
        es.put("msg.party.kick_self", "&6&lBlockly &8» &cNo puedes expulsarte a ti mismo.");
        es.put("msg.party.kicked_sender", "&6&lBlockly &8» &aHas expulsado a %player% de la party.");
        es.put("msg.party.kicked_target", "&6&lBlockly &8» &cHas sido expulsado de la party por %leader%.");
        es.put("msg.party.kicked_broadcast", "&6&lBlockly &8» &e%player% ha sido expulsado de la party.");
        es.put("msg.party.only_leader_start", "&6&lBlockly &8» &cSolo el líder puede iniciar partidas personalizadas.");

        es.put("item.party.create.name", "&aCrear Party");
        es.put("item.party.create.lore", "&7Clic para crear tu party.");
        es.put("item.party.search.name", "&eBuscar Party Pública");
        es.put("item.party.search.lore", "&7Encuentra jugadores para jugar.");
        es.put("item.party.toggle.public", "Party Pública (Clic para Cerrar)");
        es.put("item.party.toggle.private", "Party Privada (Clic para Abrir)");
        es.put("item.party.members.name", "Lista de Miembros");
        es.put("item.party.members.lore", "Mira quién está en tu party.");
        es.put("item.party.public.name", "Party de %leader%");
        es.put("item.party.public.unknown", "Party Desconocida");
        es.put("lore.party.members_count", "Miembros: ");
        es.put("lore.party.click_join", "¡Clic para entrar!");
        es.put("lore.party.leader", "Líder de Party");
        es.put("lore.party.member", "Miembro");
        es.put("lore.party.promote", "&eClic Derecho para promover a Líder.");
        es.put("lore.party.kick", "&eClic Izquierdo para expulsar.");
        es.put("word.unknown", "Desconocido");
        es.put("item.party.invite.name", "&eInvitar Jugador");
        es.put("item.party.match.name", "&6Crear Partida Personalizada");
        es.put("item.party.disband.name", "&cDisolver Party");
        es.put("item.party.leave.name", "&cSalir de Party");

        es.put("menu.cosmetics.title", "Cosméticos");
        es.put("menu.battlepass.title", "Pase de Batalla");
        es.put("menu.rewards.title", "Recompensas BP");
        es.put("menu.preferences.title", "Preferencias");
        es.put("menu.language.title", "Idioma");
        es.put("menu.blockly.title", "Blockly AI");

        
        es.put("item.hotbar.selector.name", "&aSelector de Juegos");
        es.put("item.hotbar.selector.lore", "&7¡Haz clic para elegir un juego!");
        es.put("item.hotbar.profile.name", "&aMi Perfil");
        es.put("item.hotbar.profile.lore", "&7Estadísticas y opciones.");
        es.put("item.hotbar.cosmetics.name", "&aCosméticos");
        es.put("item.hotbar.cosmetics.lore", "&7¡Personaliza tu aspecto!");
        es.put("item.hotbar.blockly.name", "&6Blockly AI");
        es.put("item.hotbar.blockly.lore", "&7Tu asistenta inteligente.");
        es.put("item.hotbar.blockly.lore2", "&7Haz clic para interactuar.");

        es.put("item.hotbar.visibility.lime.name", "&fJugadores: &aVisibles");
        es.put("item.hotbar.visibility.lime.lore", "&7Haz clic para cambiar.");
        es.put("item.hotbar.visibility.purple.name", "&fJugadores: &5Amigos");
        es.put("item.hotbar.visibility.purple.lore", "&7Haz clic para cambiar.");
        es.put("item.hotbar.visibility.gray.name", "&fJugadores: &cOcultos");
        es.put("item.hotbar.visibility.gray.lore", "&7Haz clic para cambiar.");

        es.put("item.back.name", "&cVolver");
        es.put("item.close.name", "&cCerrar");

        
        es.put("game.skywars.name", "&eSkyWars");
        es.put("game.skywars.lore1", "&7¡Lucha en las islas flotantes!");
        es.put("game.skywars.lore2", "&7Solo y Dúo.");
        es.put("game.bedwars.name", "&cBedWars");
        es.put("game.bedwars.lore1", "&7Protege tu cama y");
        es.put("game.bedwars.lore2", "&7¡destruye la de los enemigos!");
        es.put("game.partygames.name", "&dParty Games");
        es.put("game.partygames.lore1", "&7Mini-juegos rápidos y");
        es.put("game.partygames.lore2", "&7divertidos con amigos!");
        es.put("game.galaxywars.name", "&bGalaxy Wars");
        es.put("game.galaxywars.lore1", "&7Guerra espacial con");
        es.put("game.galaxywars.lore2", "&7armas láser y");
        es.put("game.galaxywars.lore3", "&7sables de luz!");
        es.put("game.skywars.start_lore", "&7Clic para iniciar una partida de SkyWars.");
        es.put("game.bedwars.start_lore", "&7Clic para iniciar una partida de BedWars.");
        es.put("game.hg.name", "&6Juegos del Hambre");
        es.put("game.hg.start_lore", "&7Clic para iniciar una partida de Juegos del Hambre.");

        
        es.put("lore.click_play", "&e¡Click izquierdo para jugar!");
        es.put("lore.right_click_favorite", "&e¡Click derecho para favorito!");
        es.put("lore.click_view", "&eClick para visualizar.");
        es.put("lore.click_select", "&eClick para seleccionar.");
        es.put("lore.selected", "&a¡Seleccionado!");
        es.put("lore.click_toggle", "&eClick para alternar.");

        
        es.put("item.cosmetics.hats.name", "&eSombreros");
        es.put("item.cosmetics.hats.lore", "&7¡Adorna tu cabeza!");
        es.put("item.cosmetics.clothes.name", "&bRopa");
        es.put("item.cosmetics.clothes.lore", "&7¡Vístete con estilo!");
        es.put("item.cosmetics.capes.name", "&dCapas");
        es.put("item.cosmetics.capes.lore", "&7¡Vuela con elegancia!");
        es.put("item.cosmetics.medals.name", "&6Medallas");
        es.put("item.cosmetics.medals.lore", "&7¡Muestra tus logros!");
        es.put("item.cosmetics.particles.name", "&aPartículas");
        es.put("item.cosmetics.particles.lore", "&7¡Brilla por donde pases!");
        es.put("item.cosmetics.emotes.name", "&eEmotes");
        es.put("item.cosmetics.emotes.lore", "&7¡Exprésate!");
        es.put("item.cosmetics.gadgets.name", "&cGadgets");
        es.put("item.cosmetics.gadgets.lore", "&7¡Juguetes divertidos!");
        es.put("item.cosmetics.pets.name", "&bMascotas");
        es.put("item.cosmetics.pets.lore", "&7¡Adopta un compañero!");
        es.put("item.cosmetics.mounts.name", "&6Monturas");
        es.put("item.cosmetics.mounts.lore", "&7¡Viaja con estilo!");
        es.put("item.cosmetics.morphs.name", "&dMorphs");
        es.put("item.cosmetics.morphs.lore", "&7¡Transfórmate!");
        es.put("item.cosmetics.miniatures.name", "&aMiniaturas");
        es.put("item.cosmetics.miniatures.lore", "&7¡Pequeños compañeros!");

        
        es.put("item.remove.name", "&cQuitar Cosmético");
        es.put("item.remove.lore", "&7Haz clic para quitar tu cosmético actual.");
        es.put("item.back.to_profile.name", "&cVolver al Perfil");
        es.put("item.back.to_profile.lore", "&7Haz clic para volver al perfil.");

        
        es.put("item.cosmetics.pets.owl.name", "&fBúho");
        es.put("item.cosmetics.pets.owl.lore", "&7Sabio y nocturno.");

        
        es.put("item.profile.head.name", "&aInformación del Jugador");
        es.put("item.profile.stats.rank", "&7Rango: %rank%");
        es.put("item.profile.stats.lastlogin", "&7Última vez: &f%date%");
        es.put("item.profile.stats.firstlogin", "&7Primera vez: &f%date%");

        es.put("item.social.friends.name", "&bAmigos");
        es.put("item.social.friends.lore", "&7Gestiona tu lista de amigos.");
        es.put("item.social.party.name", "&dParty");
        es.put("item.social.party.lore", "&7Juega con tus amigos.");
        es.put("item.social.clan.name", "&6Clan");
        es.put("item.social.clan.lore", "&7Gestiona tu clan.");
        es.put("item.social.achievements.name", "&eLogros");
        es.put("item.social.achievements.lore", "&7Mira tus logros.");

        es.put("item.stats.battlepass.name", "&6Pase de Batalla");
        es.put("item.stats.battlepass.lore", "&7Mira tu progreso y recompensas.");
        es.put("item.settings.preferences.name", "&cPreferencias");
        es.put("item.settings.preferences.lore", "&7Configura tu experiencia.");
        es.put("item.settings.language.name", "&eIdioma");

        
        for (Map.Entry<String, String> entry : pt.entrySet()) {
            es.putIfAbsent(entry.getKey(), entry.getValue());
        }
        languages.put("es_ES", es);
    }

    public String getMessage(Player player, String key) {
        String locale = "pt_BR";
        if (player != null) {
            com.blockrealm.utilities.database.PlayerData data = plugin.getPlayerRepository()
                    .getPlayer(player.getUniqueId());
            if (data != null) {
                locale = data.getLanguage();
            }
        }
        Map<String, String> lang = languages.getOrDefault(locale, languages.get("pt_BR"));
        String msg = lang.getOrDefault(key, key);
        return msg;
    }

    public String getMsg(Player player, String key) {
        return getMessage(player, key);
    }
}
