package com.example.quranlearn;

/** Local data for Surahs 105-114: Arabic text + English meaning (own wording; verify before publishing). */
public class SeedData {
    // {number, Arabic name, English name, meaning}
    public static final String[][] SURAHS = {
        {"105", "الفيل", "Al-Fil", "The Elephant"},
        {"106", "قريش", "Quraysh", "Quraysh"},
        {"107", "الماعون", "Al-Ma’un", "Small Kindnesses"},
        {"108", "الكوثر", "Al-Kawthar", "Abundance"},
        {"109", "الكافرون", "Al-Kafirun", "The Disbelievers"},
        {"110", "النصر", "An-Nasr", "Divine Support"},
        {"111", "المسد", "Al-Masad", "The Palm Fibre"},
        {"112", "الإخلاص", "Al-Ikhlas", "Sincerity"},
        {"113", "الفلق", "Al-Falaq", "The Daybreak"},
        {"114", "الناس", "An-Nas", "Mankind"}
    };

    // AYAHS[surahIndex][ayahIndex] = {Arabic, English}
    public static final String[][][] AYAHS = {
        { // 105
            {"أَلَمْ تَرَ كَيْفَ فَعَلَ رَبُّكَ بِأَصْحَابِ الْفِيلِ", "Have you not seen how your Lord dealt with the companions of the elephant?"},
            {"أَلَمْ يَجْعَلْ كَيْدَهُمْ فِي تَضْلِيلٍ", "Did He not make their scheme go astray?"},
            {"وَأَرْسَلَ عَلَيْهِمْ طَيْرًا أَبَابِيلَ", "And He sent against them flocks of birds,"},
            {"تَرْمِيهِم بِحِجَارَةٍ مِّن سِجِّيلٍ", "striking them with stones of baked clay,"},
            {"فَجَعَلَهُمْ كَعَصْفٍ مَّأْكُولٍ", "and left them like eaten-up straw."}
        },
        { // 106
            {"لِإِيلَافِ قُرَيْشٍ", "For the security of the Quraysh,"},
            {"إِيلَافِهِمْ رِحْلَةَ الشِّتَاءِ وَالصَّيْفِ", "their security in the winter and summer journeys."},
            {"فَلْيَعْبُدُوا رَبَّ هَٰذَا الْبَيْتِ", "So let them worship the Lord of this House,"},
            {"الَّذِي أَطْعَمَهُم مِّن جُوعٍ وَآمَنَهُم مِّنْ خَوْفٍ", "who fed them against hunger and made them safe from fear."}
        },
        { // 107
            {"أَرَأَيْتَ الَّذِي يُكَذِّبُ بِالدِّينِ", "Have you seen the one who denies the Judgment?"},
            {"فَذَٰلِكَ الَّذِي يَدُعُّ الْيَتِيمَ", "That is the one who pushes the orphan away,"},
            {"وَلَا يَحُضُّ عَلَىٰ طَعَامِ الْمِسْكِينِ", "and does not encourage the feeding of the poor."},
            {"فَوَيْلٌ لِّلْمُصَلِّينَ", "So woe to those who pray,"},
            {"الَّذِينَ هُمْ عَن صَلَاتِهِمْ سَاهُونَ", "but are heedless of their prayer;"},
            {"الَّذِينَ هُمْ يُرَاءُونَ", "those who only show off,"},
            {"وَيَمْنَعُونَ الْمَاعُونَ", "and refuse even small acts of kindness."}
        },
        { // 108
            {"إِنَّا أَعْطَيْنَاكَ الْكَوْثَرَ", "Indeed, We have given you abundant goodness (Al-Kawthar)."},
            {"فَصَلِّ لِرَبِّكَ وَانْحَرْ", "So pray to your Lord and sacrifice."},
            {"إِنَّ شَانِئَكَ هُوَ الْأَبْتَرُ", "Indeed, it is your enemy who is cut off."}
        },
        { // 109
            {"قُلْ يَا أَيُّهَا الْكَافِرُونَ", "Say, “O disbelievers,"},
            {"لَا أَعْبُدُ مَا تَعْبُدُونَ", "I do not worship what you worship,"},
            {"وَلَا أَنتُمْ عَابِدُونَ مَا أَعْبُدُ", "nor do you worship what I worship."},
            {"وَلَا أَنَا عَابِدٌ مَّا عَبَدتُّمْ", "Nor will I worship what you have worshipped,"},
            {"وَلَا أَنتُمْ عَابِدُونَ مَا أَعْبُدُ", "nor will you worship what I worship."},
            {"لَكُمْ دِينُكُمْ وَلِيَ دِينِ", "You have your religion, and I have mine.”"}
        },
        { // 110
            {"إِذَا جَاءَ نَصْرُ اللَّهِ وَالْفَتْحُ", "When the help of Allah comes, and the victory,"},
            {"وَرَأَيْتَ النَّاسَ يَدْخُلُونَ فِي دِينِ اللَّهِ أَفْوَاجًا", "and you see people entering the religion of Allah in crowds,"},
            {"فَسَبِّحْ بِحَمْدِ رَبِّكَ وَاسْتَغْفِرْهُ إِنَّهُ كَانَ تَوَّابًا", "then glorify your Lord with praise and ask His forgiveness. Indeed, He is ever Accepting of repentance."}
        },
        { // 111
            {"تَبَّتْ يَدَا أَبِي لَهَبٍ وَتَبَّ", "May the hands of Abu Lahab be ruined, and ruined is he."},
            {"مَا أَغْنَىٰ عَنْهُ مَالُهُ وَمَا كَسَبَ", "His wealth and what he earned did not help him."},
            {"سَيَصْلَىٰ نَارًا ذَاتَ لَهَبٍ", "He will burn in a flaming fire,"},
            {"وَامْرَأَتُهُ حَمَّالَةَ الْحَطَبِ", "and his wife, the carrier of firewood,"},
            {"فِي جِيدِهَا حَبْلٌ مِّن مَّسَدٍ", "around her neck a rope of twisted fibre."}
        },
        { // 112
            {"قُلْ هُوَ اللَّهُ أَحَدٌ", "Say, “He is Allah, the One."},
            {"اللَّهُ الصَّمَدُ", "Allah is the Eternal Refuge."},
            {"لَمْ يَلِدْ وَلَمْ يُولَدْ", "He has not begotten, nor was He begotten,"},
            {"وَلَمْ يَكُن لَّهُ كُفُوًا أَحَدٌ", "and there is none equal to Him.”"}
        },
        { // 113
            {"قُلْ أَعُوذُ بِرَبِّ الْفَلَقِ", "Say, “I seek refuge in the Lord of daybreak"},
            {"مِن شَرِّ مَا خَلَقَ", "from the evil of what He has created,"},
            {"وَمِن شَرِّ غَاسِقٍ إِذَا وَقَبَ", "from the evil of darkness when it settles,"},
            {"وَمِن شَرِّ النَّفَّاثَاتِ فِي الْعُقَدِ", "from the evil of those who blow on knots,"},
            {"وَمِن شَرِّ حَاسِدٍ إِذَا حَسَدَ", "and from the evil of an envier when he envies.”"}
        },
        { // 114
            {"قُلْ أَعُوذُ بِرَبِّ النَّاسِ", "Say, “I seek refuge in the Lord of mankind,"},
            {"مَلِكِ النَّاسِ", "the King of mankind,"},
            {"إِلَٰهِ النَّاسِ", "the God of mankind,"},
            {"مِن شَرِّ الْوَسْوَاسِ الْخَنَّاسِ", "from the evil of the whispering, retreating whisperer,"},
            {"الَّذِي يُوَسْوِسُ فِي صُدُورِ النَّاسِ", "who whispers in the hearts of mankind,"},
            {"مِنَ الْجِنَّةِ وَالنَّاسِ", "from among jinn and mankind.”"}
        }
    };
}
