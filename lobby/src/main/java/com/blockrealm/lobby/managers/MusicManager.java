package com.blockrealm.lobby.managers;

import com.blockrealm.lobby.LobbyPlugin;
import org.bukkit.Bukkit;
import org.bukkit.Instrument;
import org.bukkit.Note;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.*;

@SuppressWarnings("unused")
public class MusicManager {

    private final LobbyPlugin plugin;
    private final Set<UUID> listeners = new HashSet<>();
    private final List<Song> playlist = new ArrayList<>();
    private int currentSongIndex = 0;
    private int currentTick = 0;
    private boolean isPlaying = false;
    private BukkitRunnable musicTask;

    public MusicManager(LobbyPlugin plugin) {
        this.plugin = plugin;
        loadSongs();
        start();
    }

    private void loadSongs() {
        
        
        
        
        Song s1 = new Song("Galaxy Adventure", 32 * 8); 

        
        for (int i = 0; i < 256; i += 8) {
            s1.addNote(i, Instrument.BASS_DRUM, Note.natural(0, Note.Tone.C)); 
            if (i % 16 == 8) {
                s1.addNote(i, Instrument.SNARE_DRUM, Note.natural(0, Note.Tone.A)); 
            }
        }
        
        for (int i = 0; i < 256; i += 4) {
            s1.addNote(i, Instrument.STICKS, Note.natural(0, Note.Tone.F));
        }

        
        
        for (int i = 0; i < 64; i += 8)
            s1.addNote(i, Instrument.BASS_GUITAR, Note.natural(0, Note.Tone.C));
        for (int i = 64; i < 128; i += 8)
            s1.addNote(i, Instrument.BASS_GUITAR, Note.natural(0, Note.Tone.G));
        for (int i = 128; i < 192; i += 8)
            s1.addNote(i, Instrument.BASS_GUITAR, Note.natural(0, Note.Tone.A));
        for (int i = 192; i < 256; i += 8)
            s1.addNote(i, Instrument.BASS_GUITAR, Note.natural(0, Note.Tone.F));

        
        
        int[] melodyTicks = { 0, 2, 4, 6, 8, 12, 16, 20, 24, 28 };
        
        for (int offset = 0; offset < 256; offset += 64) {
            Note.Tone root = Note.Tone.C;
            if (offset == 64)
                root = Note.Tone.G;
            if (offset == 128)
                root = Note.Tone.A;
            if (offset == 192)
                root = Note.Tone.F;

            for (int tick : melodyTicks) {
                s1.addNote(offset + tick, Instrument.PIANO, Note.natural(1, root));
                
                s1.addNote(offset + tick + 2, Instrument.PIANO,
                        Note.natural(1, (root == Note.Tone.F ? Note.Tone.C : Note.Tone.E)));
            }
        }
        playlist.add(s1);

        
        
        Song s2 = new Song("Medieval Market", 384); 

        
        for (int i = 0; i < 384; i += 16) {
            s2.addNote(i, Instrument.BASS_GUITAR, Note.natural(0, Note.Tone.G)); 
            s2.addNote(i + 4, Instrument.PIANO, Note.natural(1, Note.Tone.G)); 
            s2.addNote(i + 8, Instrument.PIANO, Note.natural(1, Note.Tone.B)); 
            s2.addNote(i + 12, Instrument.PIANO, Note.natural(1, Note.Tone.D)); 
        }

        
        int[] melody = { 0, 4, 8, 12, 16, 24, 32 };
        for (int i = 0; i < 384; i += 64) {
            s2.addNote(i + 0, Instrument.PIANO, Note.natural(1, Note.Tone.G));
            s2.addNote(i + 8, Instrument.PIANO, Note.natural(1, Note.Tone.A));
            s2.addNote(i + 16, Instrument.PIANO, Note.natural(1, Note.Tone.B));
            s2.addNote(i + 24, Instrument.PIANO, Note.natural(1, Note.Tone.C)); 
                                                                                
            
            
            
            

            s2.addNote(i + 32, Instrument.PIANO, Note.natural(1, Note.Tone.D)); 
            
        }
        playlist.add(s2);

        
        Song s3 = new Song("Electro Rush", 320);
        for (int i = 0; i < 320; i += 4) {
            s3.addNote(i, Instrument.BASS_DRUM, Note.natural(0, Note.Tone.C));
            if (i % 8 == 4)
                s3.addNote(i, Instrument.SNARE_DRUM, Note.natural(0, Note.Tone.C));
        }
        for (int i = 0; i < 320; i += 2) {
            s3.addNote(i, Instrument.BASS_GUITAR, Note.natural(0, Note.Tone.C));
        }
        
        for (int i = 0; i < 320; i += 8) {
            s3.addNote(i, Instrument.PIANO, Note.natural(1, Note.Tone.C));
            s3.addNote(i + 2, Instrument.PIANO, Note.natural(1, Note.Tone.E));
            s3.addNote(i + 4, Instrument.PIANO, Note.natural(1, Note.Tone.G));
            s3.addNote(i + 6, Instrument.PIANO, Note.natural(1, Note.Tone.B));
        }
        playlist.add(s3);

        
        Song s4 = new Song("8-Bit Adventure", 160);
        
        
        for (int i = 0; i < 160; i += 4) {
            s4.addNote(i, Instrument.PIANO, Note.natural(0, Note.Tone.C));
            s4.addNote(i, Instrument.PIANO, Note.natural(1, Note.Tone.C));
            if (i % 8 == 0)
                s4.addNote(i, Instrument.BASS_DRUM, Note.natural(0, Note.Tone.C));
        }
        playlist.add(s4);

        
        Song s5 = new Song("Sky High", 200);
        for (int i = 0; i < 200; i += 16) {
            s5.addNote(i, Instrument.PIANO, Note.natural(1, Note.Tone.B));
            s5.addNote(i + 8, Instrument.PIANO, Note.natural(1, Note.Tone.G));
        }
        playlist.add(s5);

        
        Song s6 = new Song("Cave Mystery", 240);
        for (int i = 0; i < 240; i += 20) {
            s6.addNote(i, Instrument.PIANO, Note.natural(0, Note.Tone.E)); 
            s6.addNote(i + 10, Instrument.PIANO, Note.natural(0, Note.Tone.B));
        }
        playlist.add(s6);

        
        Song s7 = new Song("Victory Lap", 128);
        
        s7.addNote(0, Instrument.PIANO, Note.natural(1, Note.Tone.C));
        s7.addNote(4, Instrument.PIANO, Note.natural(1, Note.Tone.C));
        s7.addNote(8, Instrument.PIANO, Note.natural(1, Note.Tone.C));
        s7.addNote(12, Instrument.PIANO, Note.natural(1, Note.Tone.G));
        playlist.add(s7);

        
        Song s8 = new Song("Sunset Vibe", 300);
        for (int i = 0; i < 300; i += 10) {
            s8.addNote(i, Instrument.BASS_GUITAR, Note.natural(0, Note.Tone.A));
            s8.addNote(i + 5, Instrument.PIANO, Note.natural(1, Note.Tone.E));
        }
        playlist.add(s8);
    }

    public void start() {
        if (musicTask != null)
            return;

        musicTask = new BukkitRunnable() {
            @Override
            public void run() {
                if (playlist.isEmpty())
                    return;

                Song song = playlist.get(currentSongIndex);

                
                List<NoteData> notes = song.getNotesAt(currentTick);
                if (notes != null) {
                    for (NoteData nd : notes) {
                        for (UUID uuid : listeners) {
                            Player p = Bukkit.getPlayer(uuid);
                            if (p != null && p.isOnline()) {
                                p.playNote(p.getLocation(), nd.instrument, nd.note);
                            }
                        }
                    }
                }

                currentTick += 2; 
                if (currentTick >= song.duration) {
                    nextSong();
                }
            }
        };
        
        musicTask.runTaskTimer(plugin, 10L, 2L);
        isPlaying = true;
    }

    public void playSong(int index) {
        if (index < 0 || index >= playlist.size())
            return;
        currentSongIndex = index;
        currentTick = 0;
        
    }

    public List<String> getPlaylist() {
        List<String> names = new ArrayList<>();
        for (Song s : playlist) {
            names.add(s.name);
        }
        return names;
    }

    public String getCurrentSongName() {
        if (playlist.isEmpty())
            return "None";
        return playlist.get(currentSongIndex).name;
    }

    public void stop() {
        if (musicTask != null) {
            musicTask.cancel();
            musicTask = null;
        }
        isPlaying = false;
    }

    private void nextSong() {
        currentSongIndex++;
        if (currentSongIndex >= playlist.size()) {
            currentSongIndex = 0;
        }
        currentTick = 0;
    }

    public void addListener(Player player) {
        listeners.add(player.getUniqueId());
    }

    public void removeListener(Player player) {
        listeners.remove(player.getUniqueId());
    }

    public void toggleListener(Player player, boolean enable) {
        if (enable) {
            addListener(player);
        } else {
            removeListener(player);
        }
    }

    private static class Song {
        String name;
        int duration; 
        Map<Integer, List<NoteData>> track = new HashMap<>();

        Song(String name, int duration) {
            this.name = name;
            this.duration = duration;
        }

        void addNote(int tick, Instrument instrument, Note note) {
            track.computeIfAbsent(tick, k -> new ArrayList<>()).add(new NoteData(instrument, note));
        }

        List<NoteData> getNotesAt(int tick) {
            
            
            
            return track.get(tick);
        }
    }

    private static class NoteData {
        Instrument instrument;
        Note note;

        NoteData(Instrument instrument, Note note) {
            this.instrument = instrument;
            this.note = note;
        }
    }
}
