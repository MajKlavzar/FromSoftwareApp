package com.example.fromsoftware.data;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteDatabase;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Database(entities = {ItemEntity.class}, version = 1, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {

    public abstract ItemDao itemDao();

    private static volatile AppDatabase INSTANCE;
    private static final ExecutorService databaseWriteExecutor = Executors.newFixedThreadPool(4);

    public static AppDatabase getInstance(final Context context) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                                    AppDatabase.class, "fromsoftware_database")
                            .allowMainThreadQueries() // Simple synchronous query support for UI
                            .build();

                    if (INSTANCE.itemDao().getItemCount() == 0) {
                        INSTANCE.itemDao().insertAll(getInitialItems());
                    }
                }
            }
        }
        return INSTANCE;
    }

    public static ExecutorService getExecutor() {
        return databaseWriteExecutor;
    }

    private static List<ItemEntity> getInitialItems() {
        List<ItemEntity> items = new ArrayList<>();

        // Category: Games
        items.add(new ItemEntity(
                "Elden Ring",
                "Action RPG / Open World",
                "Games",
                "Winner of Game of the Year 2022. Set in the vast Lands Between ruled by Queen Marika.",
                "Elden Ring is a fantasy action-RPG set within a world created by Hidetaka Miyazaki and George R. R. Martin. Players embody the Tarnished, guided by grace to brandish the power of the Elden Ring and become an Elden Lord in the Lands Between. Features unprecedented freedom, spirit summons, and deep lore.",
                "img_elden_ring",
                5.0f,
                "2022",
                true
        ));

        items.add(new ItemEntity(
                "Dark Souls Remastered",
                "Action RPG / Dark Fantasy",
                "Games",
                "The legendary original masterpiece that defined the Souls-like genre in Lordran.",
                "Re-experience the critically acclaimed, genre-defining game that started it all. Beautifully remastered, return to Lordran in stunning high-definition detail running at 60fps. Dark Souls takes place in the Kingdom of Lordran where players assume the role of an Chosen Undead cursed to link the First Flame.",
                "img_dark_souls",
                4.9f,
                "2011 / 2018",
                true
        ));

        items.add(new ItemEntity(
                "Dark Souls II: Scholar of the First Sin",
                "Action RPG",
                "Games",
                "Journey to the kingdom of Drangleic to seek a cure for the curse of the Darksign.",
                "Developed by FromSoftware, Dark Souls II is the highly anticipated sequel to the 2011 hit Dark Souls. The game features unique world design, intricate build customization, dual-wielding power stancing, and the haunting lore of King Vendrick and Aldia, Scholar of the First Sin.",
                "img_dark_souls",
                4.5f,
                "2014",
                false
        ));

        items.add(new ItemEntity(
                "Dark Souls III",
                "Action RPG / Dark Fantasy",
                "Games",
                "As fires fade and the world falls into ruin, journey into Lothric to face the Lords of Cinder.",
                "Dark Souls III continues to push the boundaries with the latest, ambitious chapter in the critically-acclaimed and genre-defining series. As the flame dies down, players navigate decaying kingdoms to force the Lords of Cinder back to their thrones and decide the ultimate fate of the world.",
                "img_dark_souls",
                4.8f,
                "2016",
                true
        ));

        items.add(new ItemEntity(
                "Bloodborne",
                "Gothic / Cosmic Horror RPG",
                "Games",
                "Hunt your nightmares in the plague-ridden gothic city of Yharnam.",
                "Face your fears as you search for answers in the ancient city of Yharnam, now cursed with a strange endemic illness spreading through the streets like wildfire. Armed with trick weapons and firearms, Good Hunters navigate Victorian architecture, terrifying beasts, and Eldritch Great Ones.",
                "img_bloodborne",
                5.0f,
                "2015",
                true
        ));

        items.add(new ItemEntity(
                "Sekiro: Shadows Die Twice",
                "Action-Adventure / Shinobi",
                "Games",
                "Carve your own clever path to vengeance in Sengoku period Japan as the One-Armed Wolf.",
                "Winner of Game of the Year 2019, Sekiro: Shadows Die Twice follows a late 1500s Sengoku Japan shinobi known as Wolf on a mission to rescue his young lord, Kuro the Divine Heir, and take revenge on his arch-nemesis Genichiro Ashina with precision swordplay and prosthetic gadgets.",
                "img_sekiro",
                4.9f,
                "2019",
                false
        ));

        // Category: Bosses
        items.add(new ItemEntity(
                "Malenia, Blade of Miquella",
                "Haligtree / Demigod",
                "Bosses",
                "\"I am Malenia, Blade of Miquella. And I have never known defeat.\"",
                "Malenia is a Demigod child of Queen Marika and Radagon, born inflicted with Scarlet Rot. Known for her unmatched sword skills, waterfowl dance, and prosthetic golden arm, she fought Starscourge Radahn to a standstill in the Shattered lands of Caelid.",
                "img_boss_malenia",
                5.0f,
                "Elden Ring",
                true
        ));

        items.add(new ItemEntity(
                "Knight Artorias",
                "Abysswalker / Lordran",
                "Bosses",
                "One of Gwyn's Four Knights, corrupted by the encroaching Abyss in Oolacile.",
                "Sir Artorias possessed an unbending will of steel and unmatched skill with a greatsword. He journeyed into the Abyss to save Princess Dusk and slay Manus, Father of the Abyss, but succumbed after sacrificing his shield to protect his companion Great Grey Wolf Sif.",
                "img_boss_artorias",
                4.9f,
                "Dark Souls 1",
                true
        ));

        items.add(new ItemEntity(
                "Ornstein & Smough",
                "Anor Londo Duo",
                "Bosses",
                "The iconic duo guarding the Cathedral of Anor Londo and Princess Gwynevere.",
                "Widely regarded as one of the most memorable boss battles in gaming history. Ornstein strikes with lightning speed and a Dragonslayer Spear, while Smough crushes foes with a massive iron hammer. Defeating one empowers the remaining champion.",
                "img_boss_ornstein",
                4.8f,
                "Dark Souls 1",
                false
        ));

        items.add(new ItemEntity(
                "Ludwig, the Holy Blade",
                "First Hunter of Church",
                "Bosses",
                "A heroic hunter transformed into an abominable beast in the Hunter's Nightmare.",
                "Ludwig led the Hunters of the Healing Church into combat against the blood-crazed beasts of Yharnam. Overwhelmed by bloodlust, he transformed into a terrifying equine beast, but recovers his sanity mid-fight upon rediscovering his beloved Moonlight Greatsword.",
                "img_boss_ludwig",
                5.0f,
                "Bloodborne",
                true
        ));

        items.add(new ItemEntity(
                "Isshin, the Sword Saint",
                "Ashina Clan Founder",
                "Bosses",
                "The legendary swordmaster summoned at the peak of his youth to defend Ashina.",
                "Isshin Ashina was a warlord who conquered the land of Ashina through peerless martial mastery. In Sekiro's climax, he is resurrected from the Black Mortal Blade at the prime of his youth, wielding a katana, spear, and flintlock pistol in a duel of honor.",
                "img_boss_isshin",
                5.0f,
                "Sekiro",
                false
        ));

        // Category: Weapons & Items
        items.add(new ItemEntity(
                "Moonlight Greatsword",
                "Legendary Arcane Sword",
                "Weapons & Items",
                "The iconic recurring weapon imbued with glowing blue moonlight sorcery.",
                "A signature weapon appearing across FromSoftware games since King's Field. Infused with celestial moonlight, it fires devastating beams of magical energy with heavy charge attacks and scales with Intelligence/Arcane stats.",
                "img_weapon_moonlight",
                5.0f,
                "All Titles",
                true
        ));

        items.add(new ItemEntity(
                "Rivers of Blood",
                "Cursed Blood Katana",
                "Weapons & Items",
                "A formidable katana unleashing the bloody weapon skill 'Corpse Piler'.",
                "Wielded by Okina, a swordsman from the Land of Reeds who served Lord Mohg. The blade is stained with crimson blood and unleashes rapid slashes of bloodflame that inflict heavy Hemorrhage status on enemies.",
                "img_weapon_rivers",
                4.8f,
                "Elden Ring",
                false
        ));

        items.add(new ItemEntity(
                "Whirligig Saw",
                "Trick Weapon",
                "Weapons & Items",
                "Affectionately known as the 'Pizza Cutter', a mechanical serrated saw.",
                "A Healing Church workshop trick weapon consisting of a curved club attached to a massive dual-wheel serrated saw blade. Holding the transform attack shreds enemies continuously with brutal mechanical power.",
                "img_weapon_whirligig",
                4.9f,
                "Bloodborne",
                true
        ));

        items.add(new ItemEntity(
                "Estus Flask",
                "Sacred Recovery Item",
                "Weapons & Items",
                "An emerald flask filled with bonfire embers that restores health.",
                "The staple healing item of the Undead. Estus Flasks are linked to bonfires; drinking from them replenishes health, and they are refilled whenever the player rests at a bonfire flame.",
                "img_item_estus",
                5.0f,
                "Dark Souls",
                true
        ));

        items.add(new ItemEntity(
                "Kusabimaru",
                "Shinobi Heritage Blade",
                "Weapons & Items",
                "The heirloom katana bestowed upon Wolf by Kuro, the Divine Heir.",
                "A short sword given by Lord Kuro. Its name means 'wedge' - a samurai's sword is a wedge that binds ruler and retainer. In Wolf's hands, it deflects even the heaviest blows and pierces enemy posture.",
                "img_weapon_kusabimaru",
                4.9f,
                "Sekiro",
                false
        ));

        return items;
    }
}
