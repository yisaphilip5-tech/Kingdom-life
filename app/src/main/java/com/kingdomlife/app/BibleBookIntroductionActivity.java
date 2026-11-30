
package com.kingdomlife.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Build;
import android.view.WindowInsets;
import android.view.Gravity;
import android.view.View;
import android.widget.*;

public class BibleBookIntroductionActivity extends Activity {

    private LinearLayout page;

    private final int PURPLE = Color.rgb(30, 24, 55);
    private final int GOLD = Color.rgb(184, 134, 11);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        String book = getIntent().getStringExtra("book_name");

        if (book == null) {
            book = "Genesis";
        }

        createPage(book);
    }

    private void createPage(String book) {

        ScrollView scrollView = new ScrollView(this);
        scrollView.setFillViewport(true);
        scrollView.setBackgroundColor(Color.WHITE);

        page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setPadding(18, 10, 18, 0);
page.setBackgroundColor(Color.WHITE);

scrollView.addView(page);
setContentView(scrollView);

if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {

    scrollView.setOnApplyWindowInsetsListener((v, insets) -> {

        android.graphics.Insets bars = insets.getInsets(
                WindowInsets.Type.systemBars()
                        | WindowInsets.Type.displayCutout()
        );

        v.setPadding(
                bars.left,
                bars.top,
                bars.right,
                bars.bottom
        );

        return insets;
    });

} else {

    scrollView.setOnApplyWindowInsetsListener((v, insets) -> {

        v.setPadding(
                insets.getSystemWindowInsetLeft(),
                insets.getSystemWindowInsetTop(),
                insets.getSystemWindowInsetRight(),
                insets.getSystemWindowInsetBottom()
        );

        return insets;
    });
}

scrollView.requestApplyInsets();
        Button backButton = new Button(this);
        backButton.setText("← Back to Chapters");
        backButton.setAllCaps(false);
        backButton.setTextColor(PURPLE);
        backButton.setBackgroundColor(Color.TRANSPARENT);
        backButton.setGravity(Gravity.LEFT | Gravity.CENTER_VERTICAL);
        backButton.setOnClickListener(v -> finish());

        page.addView(backButton);

        TextView title = new TextView(this);
        title.setText("📖 Introduction to " + book);
        title.setTextSize(24);
        title.setTypeface(null, Typeface.BOLD);
        title.setTextColor(PURPLE);
        title.setPadding(0, 15, 0, 20);

        page.addView(title);

        switch (book) {
            case "Genesis":
                showGenesisIntroduction();
                break;

            case "Exodus":
                showExodusIntroduction();
                break;

            case "Leviticus":
                showLeviticusIntroduction();
                break;

            case "Numbers":
                showNumbersIntroduction();
                break;

            case "Deuteronomy":
                showDeuteronomyIntroduction();
                break;
                case "Joshua":
    showJoshuaIntroduction();
    break;

case "Judges":
    showJudgesIntroduction();
    break;

case "Ruth":
    showRuthIntroduction();
    break;
                case "1 Samuel":
    showFirstSamuelIntroduction();
    break;

case "2 Samuel":
    showSecondSamuelIntroduction();
    break;

case "1 Kings":
    showFirstKingsIntroduction();
    break;

case "2 Kings":
    showSecondKingsIntroduction();
    break;

case "1 Chronicles":
    showFirstChroniclesIntroduction();
    break;
                case "2 Chronicles":
    showSecondChroniclesIntroduction();
    break;

case "Ezra":
    showEzraIntroduction();
    break;

case "Nehemiah":
    showNehemiahIntroduction();
    break;

case "Esther":
    showEstherIntroduction();
    break;

case "Job":
    showJobIntroduction();
    break;
                case "Psalms":
    showPsalmsIntroduction();
    break;

case "Proverbs":
    showProverbsIntroduction();
    break;

case "Ecclesiastes":
    showEcclesiastesIntroduction();
    break;

case "Song of Solomon":
    showSongOfSolomonIntroduction();
    break;

case "Isaiah":
    showIsaiahIntroduction();
    break;
                case "Jeremiah":
    showJeremiahIntroduction();
    break;

case "Lamentations":
    showLamentationsIntroduction();
    break;

case "Ezekiel":
    showEzekielIntroduction();
    break;

case "Daniel":
    showDanielIntroduction();
    break;

case "Hosea":
    showHoseaIntroduction();
    break;
                case "Joel":
    showJoelIntroduction();
    break;

case "Amos":
    showAmosIntroduction();
    break;

case "Obadiah":
    showObadiahIntroduction();
    break;

case "Jonah":
    showJonahIntroduction();
    break;

case "Micah":
    showMicahIntroduction();
    break;
                case "Nahum":
    showNahumIntroduction();
    break;

case "Habakkuk":
    showHabakkukIntroduction();
    break;

case "Zephaniah":
    showZephaniahIntroduction();
    break;

case "Haggai":
    showHaggaiIntroduction();
    break;

case "Zechariah":
    showZechariahIntroduction();
    break;
                case "Malachi":
    showMalachiIntroduction();
    break;
case "Matthew":
    showMatthewIntroduction();
    break;
case "Mark":
    showMarkIntroduction();
    break;
case "Luke":
    showLukeIntroduction();
    break;
case "John":
    showJohnIntroduction();
    break;
                case "Acts":
    showActsIntroduction();
    break;
case "Romans":
    showRomansIntroduction();
    break;
case "1 Corinthians":
    show1CorinthiansIntroduction();
    break;
case "2 Corinthians":
    show2CorinthiansIntroduction();
    break;
case "Galatians":
    showGalatiansIntroduction();
    break;
                case "Ephesians":
    showEphesiansIntroduction();
    break;
case "Philippians":
    showPhilippiansIntroduction();
    break;
case "Colossians":
    showColossiansIntroduction();
    break;
case "1 Thessalonians":
    show1ThessaloniansIntroduction();
    break;
case "2 Thessalonians":
    show2ThessaloniansIntroduction();
    break;
                case "1 Timothy":
    show1TimothyIntroduction();
    break;
case "2 Timothy":
    show2TimothyIntroduction();
    break;
case "Titus":
    showTitusIntroduction();
    break;
case "Philemon":
    showPhilemonIntroduction();
    break;
case "Hebrews":
    showHebrewsIntroduction();
    break;
                case "James":
    showJamesIntroduction();
    break;
case "1 Peter":
    show1PeterIntroduction();
    break;
case "2 Peter":
    show2PeterIntroduction();
    break;
case "1 John":
    show1JohnIntroduction();
    break;
case "2 John":
    show2JohnIntroduction();
    break;
                case "3 John":
    show3JohnIntroduction();
    break;
case "Jude":
    showJudeIntroduction();
    break;
case "Revelation":
    showRevelationIntroduction();
    break;

            default:
                addSection(
                        "Introduction Coming Soon",
                        "The introduction for " + book +
                        " is being prepared."
                );
                break;
        }
    }

    private void addSection(String heading, String description) {

        TextView headingView = new TextView(this);
        headingView.setText(heading);
        headingView.setTextSize(19);
        headingView.setTypeface(null, Typeface.BOLD);
        headingView.setTextColor(PURPLE);
        headingView.setPadding(0, 20, 0, 8);

        page.addView(headingView);

        View goldLine = new View(this);
        goldLine.setBackgroundColor(GOLD);

        LinearLayout.LayoutParams lineParams =
                new LinearLayout.LayoutParams(55, 3);

        lineParams.bottomMargin = 10;
        page.addView(goldLine, lineParams);

        TextView body = new TextView(this);
        body.setText(description);
        body.setTextSize(16);
        body.setTextColor(Color.rgb(35, 35, 35));
        body.setLineSpacing(5, 1.0f);
        body.setPadding(0, 0, 0, 10);

        page.addView(body);
    }

    private void showGenesisIntroduction() {
        addSection(
                "1. Historical Background and Setting",
                "Genesis is the first book of the Bible and the " +
                "foundation of the biblical story. Its name means " +
                "beginning or origin.\n\n" +
                "It begins with the creation of the heavens and " +
                "the earth, the formation of humanity and the " +
                "beginning of human relationships with God. The " +
                "narrative later focuses on Abraham, Isaac, Jacob " +
                "and Joseph.\n\n" +
                "Its geographical settings include Mesopotamia, " +
                "Canaan and Egypt."
        );

        addSection(
                "2. Main Characters",
                "• Adam and Eve: The first man and woman in the " +
                "creation account.\n\n" +
                "• Noah: The central figure in the Flood narrative.\n\n" +
                "• Abraham: The recipient of God's covenant promises.\n\n" +
                "• Sarah: Abraham's wife and mother of Isaac.\n\n" +
                "• Isaac: Son of Abraham and father of Jacob and Esau.\n\n" +
                "• Jacob: Father of the twelve sons associated with " +
                "the tribes of Israel.\n\n" +
                "• Joseph: Jacob's son whose experiences bring the " +
                "family into Egypt.\n\n" +
                "Other important figures include Cain, Abel, Lot, " +
                "Hagar, Rebekah, Esau, Leah, Rachel and Judah."
        );

        addSection(
                "3. The Events and Narratives of Genesis",
                "CREATION AND THE BEGINNING OF HUMANITY " +
                "(Chapters 1–2)\n\n" +
                "God creates the heavens and the earth, fills the " +
                "earth with living creatures and creates humanity. " +
                "Adam and Eve are placed in the Garden of Eden.\n\n" +
                "THE FALL AND EARLY GENERATIONS (Chapters 3–5)\n\n" +
                "Adam and Eve disobey God and are sent out of Eden. " +
                "Their family grows, but conflict and sin spread " +
                "among humanity, including the death of Abel.\n\n" +
                "NOAH AND THE FLOOD (Chapters 6–10)\n\n" +
                "As human wickedness increases, God brings the Flood. " +
                "Noah, his family and the animals in the ark survive. " +
                "After the Flood, God establishes a covenant with Noah.\n\n" +
                "THE TOWER OF BABEL (Chapter 11)\n\n" +
                "Humanity attempts to build a great city and tower. " +
                "God confuses their language, scattering them across " +
                "the earth.\n\n" +
                "ABRAHAM AND GOD'S PROMISE (Chapters 12–25)\n\n" +
                "God calls Abraham to leave his homeland and promises " +
                "to make him a great nation. His journey includes " +
                "his relationship with Lot, the covenant, the birth " +
                "of Isaac and the test of his faith.\n\n" +
                "ISAAC AND JACOB (Chapters 21–36)\n\n" +
                "Isaac continues the family line. His sons Jacob and " +
                "Esau experience conflict over the birthright and " +
                "blessing. Jacob later encounters God, marries Leah " +
                "and Rachel, and becomes the father of twelve sons.\n\n" +
                "JOSEPH AND THE SETTLEMENT IN EGYPT (Chapters 37–50)\n\n" +
                "Joseph is sold into slavery by his brothers and taken " +
                "to Egypt. Through God's providence, he rises to " +
                "authority under Pharaoh. During a famine, his brothers " +
                "come to Egypt for food. Joseph reveals his identity, " +
                "forgives them and brings his family to Egypt."
        );

        addSection(
                "4. Main Themes and Spiritual Lessons",
                "• God as Creator: Everything begins with God.\n\n" +
                "• Faith and obedience: Abraham's journey demonstrates " +
                "trust in God's promises.\n\n" +
                "• Sin and its consequences: Human disobedience affects " +
                "humanity's relationship with God.\n\n" +
                "• Covenant and promises: God's promises to Abraham " +
                "become central to the biblical story.\n\n" +
                "• Forgiveness: Joseph's reconciliation with his " +
                "brothers demonstrates forgiveness.\n\n" +
                "• God's providence: God works through difficult " +
                "circumstances to accomplish His purposes."
        );

        addSection(
                "5. What to Understand Before Reading",
                "Genesis reveals the beginnings of creation, humanity, " +
                "sin, nations and God's covenant relationship with His " +
                "people.\n\n" +
                "Its events establish the foundation for understanding " +
                "the rest of the Bible, particularly the story of Israel " +
                "in Exodus."
        );
    }

    private void showExodusIntroduction() {

        addSection(
                "1. Historical Background and Setting",
                "Exodus continues the story of Jacob's family in Egypt. " +
                "The Israelites have grown into a large nation, but a " +
                "new Pharaoh enslaves them and makes their lives difficult. " +
                "God raises Moses to lead His people out of Egypt and " +
                "into freedom.\n\n" +
                "Much of the book takes place in Egypt, the wilderness " +
                "and Mount Sinai."
        );

        addSection(
                "2. Main Characters and Important People",
                "• Moses: Chosen by God to lead Israel out of Egypt.\n\n" +
                "• Aaron: Moses' brother and spokesman.\n\n" +
                "• Miriam: Moses' sister and an important leader among " +
                "the women of Israel.\n\n" +
                "• Pharaoh: The ruler of Egypt who refuses to release " +
                "the Israelites.\n\n" +
                "• Joshua: Moses' assistant and a military leader.\n\n" +
                "• Jethro: Moses' father-in-law, who gives him wise counsel."
        );

        addSection(
                "3. The Events and Narratives of Exodus",
                "ISRAEL'S SUFFERING IN EGYPT (Chapter 1)\n\n" +
                "The Israelites become numerous, and Pharaoh subjects " +
                "them to slavery.\n\n" +
                "THE BIRTH AND CALLING OF MOSES (Chapters 2–4)\n\n" +
                "Moses is preserved as a baby, grows up, flees Egypt " +
                "and later receives God's call at the burning bush.\n\n" +
                "THE TEN PLAGUES AND PASSOVER (Chapters 5–12)\n\n" +
                "God confronts Pharaoh through signs and plagues before " +
                "Israel's release. The Passover becomes a lasting " +
                "remembrance of God's deliverance.\n\n" +
                "THE CROSSING OF THE RED SEA (Chapters 13–15)\n\n" +
                "God delivers Israel from the Egyptian army by bringing " +
                "the people safely through the sea.\n\n" +
                "THE WILDERNESS JOURNEY (Chapters 16–18)\n\n" +
                "God provides food and water and teaches Israel to " +
                "depend on Him.\n\n" +
                "THE COVENANT AT MOUNT SINAI (Chapters 19–24)\n\n" +
                "God gives Israel His commandments and establishes " +
                "His covenant with the people.\n\n" +
                "THE TABERNACLE AND GOD'S PRESENCE (Chapters 25–31; 35–40)\n\n" +
                "God gives instructions for the tabernacle, and the " +
                "people eventually complete it.\n\n" +
                "THE GOLDEN CALF (Chapters 32–34)\n\n" +
                "Israel disobeys God by making an idol. Moses intercedes " +
                "for the people, and God renews the covenant."
        );

        addSection(
                "4. Main Themes and Spiritual Lessons",
                "• God's power to deliver His people.\n\n" +
                "• Faith, obedience and dependence on God.\n\n" +
                "• God's holiness and the importance of worship.\n\n" +
                "• The consequences of disobedience and idolatry.\n\n" +
                "• God's faithfulness to His covenant."
        );

        addSection(
                "5. What to Understand Before Reading",
                "Exodus explains how Israel became a nation under God's " +
                "covenant. It reveals God's power, His desire to dwell " +
                "among His people and the importance of obedience.\n\n" +
                "It also introduces the Passover, the Ten Commandments " +
                "and the tabernacle."
        );
    }

    private void showLeviticusIntroduction() {

        addSection(
                "1. Historical Background and Setting",
                "Leviticus takes place during Israel's time at Mount Sinai, " +
                "after the tabernacle has been established. It explains " +
                "how the Israelites are to worship God, offer sacrifices, " +
                "observe religious practices and live as a holy people.\n\n" +
                "The book is closely connected to the priesthood and the " +
                "responsibilities of the Levites."
        );

        addSection(
                "2. Main Characters and Important People",
                "• Moses: Receives God's instructions and communicates " +
                "them to Israel.\n\n" +
                "• Aaron: Israel's first high priest.\n\n" +
                "• Nadab and Abihu: Aaron's sons whose disobedience " +
                "brings judgment.\n\n" +
                "• Eleazar and Ithamar: Aaron's sons who continue serving " +
                "in the priesthood.\n\n" +
                "• The priests and Levites: Carry out duties connected " +
                "with worship and the tabernacle."
        );

        addSection(
                "3. The Events and Narratives of Leviticus",
                "INSTRUCTIONS ABOUT OFFERINGS (Chapters 1–7)\n\n" +
                "Different sacrifices and offerings are explained, " +
                "including burnt, grain, peace, sin and guilt offerings.\n\n" +
                "THE ORDINATION OF THE PRIESTS (Chapters 8–9)\n\n" +
                "Aaron and his sons are appointed to serve as priests.\n\n" +
                "THE DEATH OF NADAB AND ABIHU (Chapter 10)\n\n" +
                "Their disobedience demonstrates the seriousness of " +
                "approaching God in the manner He has not commanded.\n\n" +
                "CLEAN AND UNCLEAN PRACTICES (Chapters 11–15)\n\n" +
                "Instructions are given concerning food, purification " +
                "and ceremonial cleanliness.\n\n" +
                "THE DAY OF ATONEMENT (Chapter 16)\n\n" +
                "God establishes a special day for the atonement of " +
                "Israel's sins.\n\n" +
                "INSTRUCTIONS FOR HOLY LIVING (Chapters 17–22)\n\n" +
                "Israel receives commands concerning worship, relationships, " +
                "justice and priestly conduct.\n\n" +
                "THE APPOINTED FEASTS (Chapters 23–25)\n\n" +
                "God establishes sacred festivals, the Sabbath and other " +
                "important observances.\n\n" +
                "BLESSINGS, WARNINGS AND VOWS (Chapters 26–27)\n\n" +
                "God explains the blessings of obedience, the consequences " +
                "of disobedience and rules concerning dedicated things."
        );

        addSection(
                "4. Main Themes and Spiritual Lessons",
                "• God's holiness and purity.\n\n" +
                "• The seriousness of sin.\n\n" +
                "• Atonement, forgiveness and sacrifice.\n\n" +
                "• Reverence and obedience in worship.\n\n" +
                "• Loving others and living justly.\n\n" +
                "• The call to be holy before God."
        );

        addSection(
                "5. What to Understand Before Reading",
                "Leviticus is primarily a book of instructions rather " +
                "than a continuous narrative. Its laws and sacrifices " +
                "were given to Israel under the Old Covenant.\n\n" +
                "Understanding its emphasis on holiness, sacrifice " +
                "and atonement helps explain important ideas that " +
                "appear throughout the rest of the Bible."
        );
    }

    private void showNumbersIntroduction() {

        addSection(
                "1. Historical Background and Setting",
                "Numbers follows Israel's journey from Mount Sinai " +
                "towards the Promised Land. The book records the " +
                "organisation of the tribes, their wilderness experiences, " +
                "repeated acts of disobedience and God's continued guidance.\n\n" +
                "Much of its setting is the wilderness between Sinai " +
                "and the plains of Moab."
        );

        addSection(
                "2. Main Characters and Important People",
                "• Moses: Leads Israel through the wilderness.\n\n" +
                "• Aaron: Serves as high priest.\n\n" +
                "• Miriam: Moses' sister and an important figure among Israel.\n\n" +
                "• Joshua: One of the faithful spies who trusts God's promise.\n\n" +
                "• Caleb: Another faithful spy who encourages Israel " +
                "to enter the land.\n\n" +
                "• Eleazar: Aaron's son and successor in the priesthood.\n\n" +
                "• Balaam: A man summoned by Balak to curse Israel."
        );

        addSection(
                "3. The Events and Narratives of Numbers",
                "THE NUMBERING AND ORGANISATION OF ISRAEL (Chapters 1–4)\n\n" +
                "The tribes are counted and organised for their journey.\n\n" +
                "PREPARATIONS AND DEPARTURE FROM SINAI (Chapters 5–10)\n\n" +
                "Instructions are given, and Israel prepares to travel.\n\n" +
                "COMPLAINTS AND REBELLION IN THE WILDERNESS (Chapters 11–12)\n\n" +
                "The people complain, and Miriam and Aaron challenge Moses.\n\n" +
                "THE TWELVE SPIES (Chapters 13–14)\n\n" +
                "Ten spies discourage Israel, while Joshua and Caleb trust " +
                "God's promise. The people refuse to enter Canaan and " +
                "are sentenced to wander in the wilderness.\n\n" +
                "FURTHER REBELLION AND GOD'S JUDGMENT (Chapters 15–19)\n\n" +
                "The rebellion of Korah and other events reveal the " +
                "seriousness of rejecting God's authority.\n\n" +
                "THE JOURNEY TOWARDS MOAB (Chapters 20–21)\n\n" +
                "Miriam and Aaron die, Moses disobeys God at Meribah, " +
                "and Israel continues its journey.\n\n" +
                "BALAAM AND BALAK (Chapters 22–24)\n\n" +
                "Balak attempts to have Israel cursed, but God causes " +
                "blessings to be spoken instead.\n\n" +
                "ISRAEL'S DISOBEDIENCE AT PEOR (Chapter 25)\n\n" +
                "Israel falls into sin and faces judgment.\n\n" +
                "THE NEW GENERATION AND PREPARATION FOR CANAAN " +
                "(Chapters 26–36)\n\n" +
                "Israel is counted again, Joshua is appointed as Moses' " +
                "successor, and instructions are given concerning the land."
        );

        addSection(
                "4. Main Themes and Spiritual Lessons",
                "• Trusting God's promises.\n\n" +
                "• The consequences of unbelief and rebellion.\n\n" +
                "• God's patience and faithfulness.\n\n" +
                "• Leadership and responsibility.\n\n" +
                "• Obedience during difficult seasons.\n\n" +
                "• God's ability to protect and guide His people."
        );

        addSection(
                "5. What to Understand Before Reading",
                "Numbers shows the difference between a generation " +
                "that repeatedly struggles to trust God and a new " +
            "generation preparing to enter the Promised Land.\n\n" +
                "It teaches that God's promises remain dependable, " +
                "but unbelief and disobedience have serious consequences."
        );
    }
    private void showDeuteronomyIntroduction() {

        addSection(
                "1. Historical Background and Setting",
                "Deuteronomy takes place on the plains of Moab, shortly " +
                "before Israel enters the Promised Land. The generation " +
                "that left Egypt has largely passed away, and Moses " +
                "speaks to the new generation.\n\n" +
                "He reminds them of God's commands, their history and " +
                "the responsibilities that come with living in the land " +
                "God promised."
        );

        addSection(
                "2. Main Characters and Important People",
                "• Moses: Delivers his final teachings and instructions " +
                "to Israel.\n\n" +
                "• Joshua: Appointed to lead Israel after Moses.\n\n" +
                "• The Israelites: The new generation preparing to " +
                "enter Canaan.\n\n" +
                "• Eleazar: The priest serving during this period."
        );

        addSection(
                "3. The Events and Narratives of Deuteronomy",
                "A REVIEW OF ISRAEL'S JOURNEY (Chapters 1–4)\n\n" +
                "Moses reminds the people of their journey, victories, " +
                "failures and God's faithfulness.\n\n" +
                "THE COMMANDMENTS AND COVENANT (Chapters 5–11)\n\n" +
                "Moses repeats important commandments and calls Israel " +
                "to love and obey God.\n\n" +
                "INSTRUCTIONS FOR LIFE IN THE PROMISED LAND " +
                "(Chapters 12–26)\n\n" +
                "Laws concerning worship, leadership, justice, family " +
                "life and community responsibilities are explained.\n\n" +
                "BLESSINGS AND CURSES (Chapters 27–30)\n\n" +
                "Israel is reminded of the consequences of obedience " +
                "and disobedience and is urged to choose life.\n\n" +
                "JOSHUA'S APPOINTMENT AND MOSES' FINAL INSTRUCTIONS " +
                "(Chapter 31)\n\n" +
                "Joshua is appointed as the next leader.\n\n" +
                "THE SONG AND BLESSING OF MOSES (Chapters 32–33)\n\n" +
                "Moses gives a song of warning and praise and blesses " +
                "the tribes of Israel.\n\n" +
                "THE DEATH OF MOSES (Chapter 34)\n\n" +
            "Moses views the Promised Land from Mount Nebo before " +
                "his death."
        );

        addSection(
                "4. Main Themes and Spiritual Lessons",
                "• Loving God wholeheartedly.\n\n" +
                "• Remembering God's faithfulness.\n\n" +
                "• Obedience and covenant responsibility.\n\n" +
                "• Passing faith and instruction to the next generation.\n\n" +
                "• The consequences of choices.\n\n" +
                "• Remaining faithful to God in times of prosperity " +
                "and difficulty."
        );

        addSection(
                "5. What to Understand Before Reading",
                "Deuteronomy is largely made up of Moses' final speeches " +
                "to Israel. It revisits important laws and events from " +
                "earlier books, preparing the new generation for life " +
                "in Canaan.\n\n" +
                "Its central message is that God's people must remember " +
                "Him, love Him and remain faithful to His commands."
        );
    }
    
private void showJoshuaIntroduction() {

    addSection("Historical Background and Setting",
            "Joshua continues the story of Israel after the death of Moses. The Israelites have reached the edge of Canaan, the land God promised to their ancestors. Under Joshua's leadership, they enter the land, face its inhabitants, and begin settling among the territories assigned to the tribes.");

    addSection("Main Characters and Important People",
            "Joshua is the central leader who succeeds Moses. Rahab helps the Israelite spies in Jericho. Caleb stands out for his faithfulness and courage. Eleazar serves as priest, while the leaders of the twelve tribes take part in receiving their inheritance.");

    addSection("Events and Narratives",
            "Joshua 1–5 describes Joshua's appointment, the preparation to cross the Jordan, Rahab's assistance to the spies, and Israel's crossing of the river. Joshua 6–12 records the fall of Jericho and the campaigns against several Canaanite cities, including the defeat at Ai and the victory that follows. Joshua 13–21 describes the division of the land among the tribes. Joshua 22 records the events surrounding the altar built by the eastern tribes. In Joshua 23–24, Joshua gives his final instructions and renews Israel's commitment to serve God.");

    addSection("Main Themes and Spiritual Lessons",
            "The book highlights God's faithfulness to His promises, courage, obedience, leadership, and the importance of remaining faithful to God. It also shows that disobedience has consequences and that God's people must make deliberate choices about whom they will serve.");

    addSection("What to Understand Before Reading",
            "Joshua is not simply a record of battles and land distribution. It shows the continuation of God's promise to Abraham and the responsibility Israel had after receiving the land. Pay attention to Joshua's leadership, Israel's obedience and failures, and the repeated call to remain faithful to God.");
}

private void showJudgesIntroduction() {

    addSection("Historical Background and Setting",
            "Judges describes Israel's life in Canaan after the generation of Joshua. The tribes are settled in different territories, but Israel has no permanent human king. During this period, the people repeatedly turn away from God and face oppression from surrounding nations. God raises judges to deliver them and provide leadership.");

    addSection("Main Characters and Important People",
            "The major judges include Othniel, Ehud, Shamgar, Deborah, Gideon, Jephthah, and Samson. Deborah serves as both a prophetess and a judge, while Barak joins her in the battle against Sisera. Other important people include Abimelech, Delilah, and the Levite whose story appears near the end of the book.");

    addSection("Events and Narratives",
            "Judges 1–2 describes Israel's incomplete conquest of the land and introduces the repeated pattern of disobedience, oppression, crying out to God, and deliverance. Judges 3–5 records the victories associated with Othniel, Ehud, Shamgar, Deborah, and Barak. Judges 6–8 tells the story of Gideon and his victory over Midian. Judges 9–12 covers Abimelech, Jephthah, and other judges. Judges 13–16 follows Samson's life, his conflict with the Philistines, and his final victory. Judges 17–21 presents accounts of religious corruption, violence, and disorder among the tribes.");

    addSection("Main Themes and Spiritual Lessons",
            "The book warns against disobedience, idolatry, compromise, and forgetting God. It demonstrates God's mercy when His people cry out to Him, but also reveals the damage caused by repeated rebellion. It highlights the need for faithful leadership and a people committed to God's ways.");

    addSection("What to Understand Before Reading",
            "Judges contains difficult accounts of violence, injustice, and moral failure. These events should not be treated as examples to imitate. They reveal the condition of Israel when the people repeatedly abandoned God's instructions. Notice the repeated cycle of rebellion and deliverance, and how the book's final chapters show the seriousness of Israel's spiritual decline.");
}

private void showRuthIntroduction() {

    addSection("Historical Background and Setting",
            "Ruth takes place during the period of the judges, when Israel experienced widespread instability. The story begins in Bethlehem during a famine and moves to Moab, where Naomi's family has settled. It later returns to Bethlehem, where the events surrounding Ruth, Boaz, and Naomi unfold.");

    addSection("Main Characters and Important People",
            "Ruth is a Moabite woman who remains loyal to Naomi, her mother-in-law. Naomi experiences grief and hardship but later finds renewed hope. Boaz is a respected man from Bethlehem who shows kindness and becomes Ruth's family redeemer. Other important people include Ruth's first husband, Mahlon, and the nearer family redeemer who is not named.");

    addSection("Events and Narratives",
            "Ruth 1 describes Naomi's journey from Moab back to Bethlehem with Ruth, who chooses to remain with her. Ruth 2 tells how Ruth gathers leftover grain in the field of Boaz, who treats her with kindness. Ruth 3 describes Naomi's guidance and Ruth's appeal to Boaz to act as her family redeemer. Ruth 4 records the legal arrangement at the city gate, the marriage of Ruth and Boaz, the birth of their son Obed, and the family line that leads to King David.");

    addSection("Main Themes and Spiritual Lessons",
            "Ruth highlights loyalty, kindness, faithfulness, humility, family responsibility, and God's providence. It shows how God can work through ordinary decisions and relationships, even during difficult circumstances. The story also demonstrates that God's care extends beyond Israel to people from other nations.");

    addSection("What to Understand Before Reading",
            "Ruth is a short story set during a troubled period in Israel's history. Understanding the family redeemer's role helps explain Boaz's actions and the events at the city gate. Pay attention to Ruth's loyalty, Naomi's changing circumstances, and the connection between Ruth's family and the ancestry of David.");
}
    
private void showFirstSamuelIntroduction() {

    addSection("Historical Background and Setting",
            "1 Samuel describes Israel's transition from the period of the judges to the establishment of the monarchy. Israel is still organised around its tribes, but the people desire a king to lead them. The events take place mainly in Israel, with important locations including Shiloh, Ramah, Mizpah, and the territory of the Philistines.");

    addSection("Main Characters and Important People",
            "Samuel is a prophet and judge who plays a major role in Israel's transition to kingship. Hannah is his mother, whose prayer and dedication are central to his birth and early life. Eli serves as priest at Shiloh. Saul becomes Israel's first king, while David is anointed as the future king. Jonathan, Saul's son, becomes David's close friend. Other important people include Samuel's sons, Goliath, and Abigail.");

    addSection("Events and Narratives",
            "1 Samuel 1–3 describes Hannah's prayer, Samuel's birth, and his calling by God. Chapters 4–7 record the capture and return of the Ark of the Covenant and Samuel's leadership. Chapters 8–12 explain Israel's demand for a king, Saul's selection, and his confirmation as king. Chapters 13–15 describe Saul's military challenges and his disobedience, leading to God's rejection of him as king. Chapters 16–20 introduce David, his victory over Goliath, his growing popularity, and his friendship with Jonathan. Chapters 21–27 follow David as he escapes Saul's pursuit. Chapters 28–31 describe Saul's final days and his death in battle.");

    addSection("Main Themes and Spiritual Lessons",
            "The book highlights prayer, obedience, faith, humility, leadership, and God's sovereignty. It shows that outward appearance and position do not determine a person's worth before God. Saul's life warns against disobedience, while David's faith in God demonstrates courage and dependence on Him.");

    addSection("What to Understand Before Reading",
            "1 Samuel introduces the beginning of Israel's monarchy. Pay attention to the differences between Samuel, Saul, and David, and understand why Saul loses God's favour. David is anointed in this book, but he does not immediately become king over all Israel.");
}

private void showSecondSamuelIntroduction() {

    addSection("Historical Background and Setting",
            "2 Samuel focuses on David's reign as king of Israel after the death of Saul. David first rules over Judah from Hebron and later becomes king over all Israel, establishing Jerusalem as his capital. The book records the successes, conflicts, family troubles, and consequences of decisions during his reign.");

    addSection("Main Characters and Important People",
            "David is the central figure and king of Israel. Joab serves as his military commander, while Nathan is the prophet who confronts him over his wrongdoing. Bathsheba becomes David's wife, and their son Solomon later succeeds him. Other important people include Abner, Ish-bosheth, Mephibosheth, Absalom, Amnon, Tamar, and Hushai.");

    addSection("Events and Narratives",
            "2 Samuel 1–4 describes David's response to Saul's death, his reign over Judah, and the conflict between the houses of David and Saul. Chapters 5–10 record David's establishment as king over all Israel, the capture of Jerusalem, the bringing of the Ark, God's covenant with David, and his military victories. Chapters 11–12 describe David's sin involving Bathsheba and Uriah and Nathan's confrontation with him. Chapters 13–18 recount the troubles within David's family, Absalom's rebellion, and Absalom's death. Chapters 19–20 describe David's return to Jerusalem and further unrest. Chapters 21–24 contain accounts of national events, David's final reflections, and the census that brings judgment upon Israel.");

    addSection("Main Themes and Spiritual Lessons",
            "The book explores God's covenant promises, leadership, repentance, justice, mercy, and the consequences of sin. David's life shows that even a person chosen by God can make serious mistakes, but it also demonstrates the importance of acknowledging wrongdoing and turning back to God.");

    addSection("What to Understand Before Reading",
            "2 Samuel continues directly from 1 Samuel. David's reign includes both remarkable achievements and painful failures. Pay attention to God's covenant with David, the consequences of David's actions, and the difference between God's promises and the personal conduct of those who receive them.");
}

private void showFirstKingsIntroduction() {

    addSection("Historical Background and Setting",
            "1 Kings begins near the end of David's reign and follows the establishment of Solomon's kingdom. After Solomon's reign, the united kingdom divides into two: Israel in the north and Judah in the south. The book follows the kings of both kingdoms and the spiritual condition of the nation.");

    addSection("Main Characters and Important People",
            "David appears at the beginning of the book, while Solomon becomes the main figure in its early chapters. Other important people include Bathsheba, Nathan, Adonijah, the Queen of Sheba, Jeroboam, Rehoboam, Elijah, Ahab, Jezebel, and Naboth.");

    addSection("Events and Narratives",
            "1 Kings 1–2 describes the struggle over David's successor and Solomon's establishment as king. Chapters 3–4 highlight Solomon's request for wisdom and the prosperity of his kingdom. Chapters 5–8 describe the preparation, construction, and dedication of the temple in Jerusalem. Chapters 9–11 record Solomon's achievements, wealth, foreign relationships, and eventual turning away from God. Chapters 12–14 describe the division of the kingdom under Rehoboam and Jeroboam. Chapters 15–16 record the reigns of several kings in Israel and Judah. Chapters 17–19 introduce Elijah and his confrontation with Baal worship, including the events on Mount Carmel. Chapters 20–22 describe conflicts involving Ahab, Naboth's vineyard, and the death of Ahab.");

    addSection("Main Themes and Spiritual Lessons",
            "The book emphasises wisdom, faithfulness, worship, obedience, and the dangers of idolatry. Solomon's life shows that great wisdom and success do not guarantee continued faithfulness. The division of the kingdom demonstrates the serious consequences of disobedience, while Elijah's ministry calls the people back to God.");

    addSection("What to Understand Before Reading",
            "1 Kings introduces the history of the divided kingdom. Learn to distinguish between the northern kingdom of Israel and the southern kingdom of Judah. The book frequently evaluates kings according to their faithfulness or unfaithfulness to God. Pay attention to the prophets and their messages to the kings.");
}

private void showSecondKingsIntroduction() {

    addSection("Historical Background and Setting",
            "2 Kings continues the history of the divided kingdoms of Israel and Judah. Both kingdoms experience political struggles, idolatry, and repeated warnings from God's prophets. The northern kingdom eventually falls to Assyria, while Judah continues for a time before Jerusalem is captured by Babylon and many people are taken into exile.");

    addSection("Main Characters and Important People",
            "Elijah and Elisha are the major prophets in the early part of the book. Other important people include Jehu, Naaman, Hezekiah, Josiah, Isaiah, Sennacherib, Manasseh, Nebuchadnezzar, and several kings of Israel and Judah.");

    addSection("Events and Narratives",
            "2 Kings 1–2 records the final ministry of Elijah and the beginning of Elisha's prophetic work. Chapters 3–8 describe Elisha's miracles and his involvement in events affecting Israel and surrounding nations. Chapters 9–10 record Jehu's rise and the removal of Ahab's family. Chapters 11–12 describe the preservation of the royal line through Joash and repairs to the temple. Chapters 13–17 follow the declining northern kingdom and its eventual conquest by Assyria. Chapters 18–20 describe Hezekiah's reforms, the Assyrian threat, and his illness. Chapters 21–23 record the reigns of Manasseh, Amon, and Josiah, including Josiah's reforms after the Book of the Law is found. Chapter 24–25 describe Judah's final decline, the Babylonian attacks, the destruction of Jerusalem and the temple, and the exile.");

    addSection("Main Themes and Spiritual Lessons",
            "The book highlights God's patience, justice, prophetic warnings, repentance, and the consequences of persistent disobedience. It shows that political strength cannot protect a nation that continually rejects God. It also demonstrates God's ability to work through faithful people even during national decline.");

    addSection("What to Understand Before Reading",
            "2 Kings completes the historical account of the divided kingdom and explains how both kingdoms eventually fall. Keep track of Israel in the north and Judah in the south. Notice how the kings respond to God's word through the prophets and how their decisions affect the nation.");
}

private void showFirstChroniclesIntroduction() {

    addSection("Historical Background and Setting",
            "1 Chronicles retells important parts of Israel's history, beginning with genealogies and moving towards the reign of David. It gives special attention to the tribe of Judah, the royal family, the Levites, and the organisation of worship. The book also looks back at Israel's history from the perspective of a community seeking to understand its identity, heritage, and relationship with God.");

    addSection("Main Characters and Important People",
            "Adam and the generations that follow appear in the opening genealogies. David is the central figure in the historical narrative. Other important people include Saul, Samuel, Nathan, Joab, the leaders of Israel, and the Levites and priests responsible for worship. Solomon is introduced as David's appointed successor.");

    addSection("Events and Narratives",
            "1 Chronicles 1–9 presents genealogies tracing the generations from Adam through the tribes of Israel, including the descendants of Judah, Levi, and Benjamin. Chapter 10 recounts Saul's death. Chapters 11–12 describe David's rise to kingship and the warriors who support him. Chapters 13–16 record David's efforts to bring the Ark of the Covenant to Jerusalem and organise its worship. Chapters 17–21 describe God's covenant with David, his victories, his military organisation, and the census that brings judgment. Chapters 22–29 focus on David's preparations for the temple, the organisation of the priests, Levites, musicians, and other workers, and his final instructions and arrangements for Solomon to build the temple.");

    addSection("Main Themes and Spiritual Lessons",
            "The book emphasises God's faithfulness across generations, the importance of worship, the value of spiritual heritage, and the responsibility of leadership. It highlights the central place of God's presence among His people and the importance of preparing faithfully for the work entrusted to future generations.");

    addSection("What to Understand Before Reading",
            "1 Chronicles overlaps with parts of 2 Samuel but presents the history with particular attention to David, the temple, and organised worship. The genealogies may seem lengthy, but they show the connections between Israel's generations and tribes. Pay attention to David's preparations for the temple and the organisation of worship.");
}
    
private void showSecondChroniclesIntroduction() {

    addSection("Historical Background and Setting",
            "2 Chronicles continues the history of Israel, beginning with Solomon's reign and focusing mainly on the southern kingdom of Judah. It gives particular attention to the temple in Jerusalem, the worship of God, and the spiritual decisions of Judah's kings. The book ends with Jerusalem's destruction and the beginning of the return from exile.");

    addSection("Main Characters and Important People",
            "Solomon is the central figure in the opening chapters. Other important people include Rehoboam, Abijah, Asa, Jehoshaphat, Joash, Uzziah, Hezekiah, Manasseh, Josiah, and the priests and Levites who served in the temple. Cyrus, king of Persia, appears at the end of the book.");

    addSection("Events and Narratives",
            "2 Chronicles 1–9 describes Solomon's wisdom, wealth, construction of the temple, and dedication of it to God. Chapters 10–12 record the division of the kingdom and Rehoboam's reign. Chapters 13–20 describe the reigns of Abijah, Asa, and Jehoshaphat, including their battles and religious reforms. Chapters 21–28 follow several kings of Judah and the spiritual and political troubles during their reigns. Chapters 29–32 focus on Hezekiah's reforms, the restoration of temple worship, and the Assyrian threat. Chapters 33–35 describe Manasseh's later repentance, Amon's reign, and Josiah's reforms. Chapter 36 records Judah's final decline, Jerusalem's destruction, the exile, and Cyrus's decree allowing the people to return.");

    addSection("Main Themes and Spiritual Lessons",
            "The book emphasises worship, repentance, obedience, humility, and God's faithfulness. It repeatedly shows how the spiritual decisions of leaders affect the nation. It also demonstrates that God responds to genuine repentance and calls His people to seek Him sincerely.");

    addSection("What to Understand Before Reading",
            "2 Chronicles overlaps with the history in Kings but gives special attention to Judah, the temple, and worship. Notice how different kings respond to God's instructions and how their decisions influence the spiritual condition of the nation.");
}

private void showEzraIntroduction() {

    addSection("Historical Background and Setting",
            "Ezra describes the return of Jewish exiles from Babylon to Jerusalem under Persian rule. The people return to their homeland after the destruction of Jerusalem and the temple. Their main concerns include rebuilding the temple, restoring worship, and renewing their commitment to God's Law.");

    addSection("Main Characters and Important People",
            "Zerubbabel leads the first group of returning exiles, while Jeshua serves as high priest. Haggai and Zechariah encourage the people through their prophetic messages. Ezra is a scribe and teacher of God's Law who leads a later group back to Jerusalem. Persian rulers Cyrus, Darius, and Artaxerxes also feature in the account.");

    addSection("Events and Narratives",
            "Ezra 1–2 records Cyrus's decree permitting the return, the restoration of temple articles, and the list of returning families. Chapters 3–6 describe the rebuilding of the altar and temple, opposition to the work, encouragement from the prophets, and the eventual completion of the temple. Chapters 7–8 introduce Ezra, his journey to Jerusalem, and the people who travel with him. Chapters 9–10 describe Ezra's response to the people's unfaithfulness in their marriages and his efforts to lead them towards obedience to God's Law.");

    addSection("Main Themes and Spiritual Lessons",
            "Ezra highlights restoration, worship, obedience, repentance, and the importance of God's Word. It shows that rebuilding a community involves more than restoring buildings; it also requires spiritual renewal and commitment to God's instructions.");

    addSection("What to Understand Before Reading",
            "Ezra takes place after the Babylonian exile and records important stages in the restoration of Jerusalem. The rebuilding of the temple and Ezra's teaching ministry are central to the book. Pay attention to the difference between the first group of returning exiles and Ezra's later journey.");
}

private void showNehemiahIntroduction() {

    addSection("Historical Background and Setting",
            "Nehemiah takes place during the period when some Jewish people have returned from exile but Jerusalem remains in a weakened condition. Its walls and gates are damaged, leaving the city vulnerable. Nehemiah receives permission from the Persian king to travel to Jerusalem and organise the rebuilding of the city's walls.");

    addSection("Main Characters and Important People",
            "Nehemiah is the central leader who organises the rebuilding of Jerusalem's walls. Ezra is the priest and teacher of God's Law. Other important people include King Artaxerxes, Sanballat, Tobiah, Geshem, Hanani, and the priests, officials, and families who participate in the restoration.");

    addSection("Events and Narratives",
            "Nehemiah 1–2 describes Nehemiah's concern for Jerusalem, his prayer, and his journey to the city with royal permission. Chapters 3–4 record the rebuilding of the walls and opposition from surrounding enemies. Chapters 5–6 describe Nehemiah's response to economic injustice among the people, continued opposition, and the completion of the wall. Chapters 7–10 cover the registration of the returned community, the public reading of God's Law by Ezra, confession, repentance, and the renewal of the covenant. Chapters 11–12 describe the settlement and dedication of Jerusalem. Chapter 13 records reforms Nehemiah introduces after returning to Jerusalem.");

    addSection("Main Themes and Spiritual Lessons",
            "The book emphasises prayer, courage, leadership, perseverance, unity, justice, and faithfulness to God. Nehemiah's example shows the importance of combining prayer with responsible action. It also demonstrates that physical restoration must be accompanied by spiritual renewal.");

    addSection("What to Understand Before Reading",
            "Nehemiah follows the return from exile and continues the restoration story found in Ezra. The rebuilding of the wall is only part of the book; the people's renewed relationship with God's Law is equally important. Notice how Nehemiah responds to opposition and addresses problems within the community.");
}

private void showEstherIntroduction() {

    addSection("Historical Background and Setting",
            "Esther takes place among Jewish people living in the Persian Empire rather than in Jerusalem. Much of the story unfolds in the royal palace at Shushan, the Persian capital. The Jewish community faces a serious threat when a royal official plans to destroy them, and events within the palace become important to their survival.");

    addSection("Main Characters and Important People",
            "Esther is a Jewish woman who becomes queen of Persia. Mordecai, her cousin and guardian, encourages her to act on behalf of her people. King Ahasuerus rules the Persian Empire, while Haman becomes the official who plots against the Jews. Other important characters include Vashti and the king's advisers.");

    addSection("Events and Narratives",
            "Esther 1 describes Queen Vashti's removal from her position. Chapter 2 records Esther's selection as queen and Mordecai's discovery of a plot against the king. Chapters 3–4 describe Haman's plan to destroy the Jews and Mordecai's appeal for Esther to intervene. Chapters 5–7 recount Esther's banquets, Haman's growing pride, the king's sleepless night, and Haman's downfall. Chapters 8–9 describe the royal decree allowing the Jews to defend themselves, their deliverance, and the beginning of the celebration of Purim. Chapter 10 records Mordecai's influence and honour.");

    addSection("Main Themes and Spiritual Lessons",
            "Esther highlights courage, providence, responsibility, wisdom, and the importance of standing for others. Although God's name is not directly mentioned in the book, the events reveal how circumstances can work together for the preservation of His people. It also shows that position and influence can carry great responsibility.");

    addSection("What to Understand Before Reading",
            "Esther is set in the Persian Empire during the Jewish exile. Understanding the relationship between Esther and Mordecai helps explain the decisions they make. Pay attention to how Esther uses her position, how pride affects Haman, and how the threatened destruction of the Jews is overturned.");
}

private void showJobIntroduction() {

    addSection("Historical Background and Setting",
            "Job is a wisdom book that explores suffering, faith, human limitations, and God's wisdom. Its setting is the land of Uz, where Job lives as a prosperous and respected man. The book presents conversations between Job and his friends as they try to understand the suffering he experiences.");

    addSection("Main Characters and Important People",
            "Job is the central character, a man described as upright and faithful to God. His wife appears during his suffering. His three friends, Eliphaz, Bildad, and Zophar, visit him and offer explanations for his condition. Elihu speaks later in the book, while God addresses Job towards the end.");

    addSection("Events and Narratives",
            "Job 1–2 introduces Job's character, his suffering, and the loss of his possessions, children, and health. Chapters 3–14 record Job's first speeches and discussions with Eliphaz, Bildad, and Zophar. Chapters 15–21 continue the debates as Job defends his integrity and questions why the wicked sometimes prosper. Chapters 22–27 contain further arguments and Job's responses. Chapters 28–31 reflect on wisdom, Job's understanding of his former life, and his defence of his conduct. Chapters 32–37 present Elihu's speeches. Chapters 38–41 record God's response, revealing His wisdom and power through questions about creation and the natural world. Chapter 42 describes Job's response, God's correction of his friends, and the restoration that follows.");

    addSection("Main Themes and Spiritual Lessons",
            "Job explores suffering, faith, patience, wisdom, justice, and the limits of human understanding. It challenges the assumption that every hardship is a direct punishment for personal wrongdoing. It teaches that people do not always understand God's purposes and should approach Him with humility and trust.");

    addSection("What to Understand Before Reading",
            "Job is not a simple explanation of why suffering happens. Its conversations contain different human perspectives, and not every statement made by Job's friends represents God's truth. Pay attention to the difference between their arguments, Job's honest questions, Elihu's speeches, and God's final response.");
}
    
private void showPsalmsIntroduction() {

    addSection("Historical Background and Setting",
            "Psalms is a collection of prayers, songs, praises, laments, and reflections used in the worship and spiritual life of God's people. The psalms arise from different experiences and periods in Israel's history. They express personal struggles, national celebrations, repentance, thanksgiving, and confidence in God.");

    addSection("Main Characters and Important People",
            "David is associated with many of the psalms, but the collection also includes works connected with Asaph, the sons of Korah, Solomon, Moses, Heman, and Ethan. The psalms frequently speak of God, Israel, the righteous, the wicked, kings, enemies, and people seeking God's help.");

    addSection("Events and Narratives",
            "Psalms is not arranged as one continuous historical narrative. Instead, its 150 chapters contain different forms of worship and reflection. Psalms 1–2 introduce the importance of God's instruction and His appointed King. Psalms 3–41 include many personal prayers, praises, and cries for help. Psalms 42–72 contain further expressions of longing for God, worship, and kingship. Psalms 73–89 reflect on God's justice, the struggles of His people, and His covenant. Psalms 90–106 explore human weakness, God's eternal rule, and His faithfulness. Psalms 107–150 emphasise thanksgiving, God's Word, praise, and worship, ending with a series of calls to praise the Lord.");

    addSection("Main Themes and Spiritual Lessons",
            "The book highlights worship, prayer, thanksgiving, repentance, trust, forgiveness, God's holiness, and His faithfulness. It teaches that people can approach God honestly in moments of joy, fear, sorrow, and uncertainty. It also reminds readers that God remains worthy of praise in every circumstance.");

    addSection("What to Understand Before Reading",
            "Psalms contains different types of writing, including praise, lament, thanksgiving, wisdom, and royal psalms. Some express personal experiences, while others speak for the whole community. Read each psalm carefully and consider its message rather than assuming every chapter follows the same pattern.");
}

private void showProverbsIntroduction() {

    addSection("Historical Background and Setting",
            "Proverbs is a book of biblical wisdom that teaches people how to live with understanding, discipline, integrity, and reverence for God. It contains collections of wise sayings, instructions, observations, and comparisons about everyday life. Much of its teaching is presented as guidance from a father or teacher to a learner.");

    addSection("Main Characters and Important People",
            "Solomon is associated with many of the proverbs, although the book also identifies sayings and collections connected with other contributors. These include the wise, Agur, and King Lemuel. The book frequently uses the figures of a wise person, a fool, a righteous person, a wicked person, and a person seeking instruction.");

    addSection("Events and Narratives",
            "Proverbs is not a continuous story but a collection of wisdom teachings. Chapters 1–9 introduce the purpose of wisdom and repeatedly encourage the reader to seek understanding and avoid foolishness. Chapters 10–22 contain many short sayings dealing with speech, work, honesty, relationships, wealth, discipline, and righteous living. Proverbs 22–24 includes further sayings of the wise. Chapters 25–29 contain additional collections, including proverbs associated with Solomon and collected during Hezekiah's reign. Chapters 30–31 present the sayings of Agur and Lemuel, followed by the description of a virtuous woman.");

    addSection("Main Themes and Spiritual Lessons",
            "The book emphasises the fear of the Lord as the beginning of knowledge and wisdom. It teaches discipline, honesty, humility, diligence, self-control, wise speech, justice, and responsible relationships. It also warns against pride, laziness, dishonesty, anger, and foolish decisions.");

    addSection("What to Understand Before Reading",
            "Proverbs offers general principles for wise living rather than a promise that every good decision will always produce an easy outcome. Some sayings use comparisons and poetic language to communicate their lessons. Read them thoughtfully and consider how they apply to character, decisions, relationships, and daily responsibilities.");
}

private void showEcclesiastesIntroduction() {

    addSection("Historical Background and Setting",
            "Ecclesiastes is a wisdom book that examines human life, work, pleasure, achievement, wealth, and the search for meaning. The speaker identifies himself as the Preacher and describes experiences involving wisdom, possessions, accomplishments, and the passing nature of earthly things. The book encourages readers to consider life in the light of God and human limitations.");

    addSection("Main Characters and Important People",
            "The central speaker is the Preacher, also called Qoheleth. He presents his observations about life and addresses the reader as someone seeking wisdom. God is central to the book's reflections, particularly concerning human responsibility, mortality, and the meaning of life.");

    addSection("Events and Narratives",
            "Ecclesiastes is arranged as a series of reflections rather than a continuous story. Chapter 1 introduces the search for meaning and the repetition of human experiences. Chapter 2 examines pleasure, possessions, achievements, and wisdom. Chapters 3–4 reflect on seasons of life, injustice, work, companionship, and human struggles. Chapters 5–6 discuss worship, wealth, possessions, and contentment. Chapters 7–8 offer observations about wisdom, righteousness, leadership, and human limitations. Chapters 9–11 consider death, uncertainty, wise living, and the importance of using opportunities responsibly. Chapter 12 reflects on ageing, remembering the Creator, and the final responsibility of humanity before God.");

    addSection("Main Themes and Spiritual Lessons",
            "The book explores the temporary nature of earthly achievements, the limits of human wisdom, the uncertainty of life, and the importance of fearing God. It teaches gratitude for daily blessings and reminds readers that possessions, pleasure, and success cannot provide lasting meaning apart from God.");

    addSection("What to Understand Before Reading",
            "Ecclesiastes contains honest questions and observations about life's difficulties. Some statements describe what appears to happen in the world rather than presenting a complete statement of biblical truth. Read the entire book to understand how its reflections lead towards the concluding instruction to fear God and keep His commandments.");
}

private void showSongOfSolomonIntroduction() {

    addSection("Historical Background and Setting",
            "Song of Solomon, also called the Song of Songs, is a poetic book celebrating love, affection, beauty, commitment, and the relationship between a bride and bridegroom. Its poems use images from gardens, nature, fragrance, and the countryside. The book presents love as something valuable and worthy of appreciation within its proper setting.");

    addSection("Main Characters and Important People",
            "The main voices in the poems are the beloved woman, her beloved man, and the daughters of Jerusalem, who sometimes respond to or speak with the woman. Solomon is named in the book, although the interpretation of his precise role in the poems has been discussed by readers and scholars.");

    addSection("Events and Narratives",
            "The book is a collection of love poems rather than a straightforward historical narrative. Song of Solomon 1–2 introduces the lovers' affection and their expressions of admiration. Chapters 3–4 describe longing, the search for the beloved, and poetic descriptions of beauty. Chapters 5–6 explore separation, searching, reunion, and renewed admiration. Chapters 7–8 celebrate affection, commitment, and the strength of love, ending with reflections on love's enduring value.");

    addSection("Main Themes and Spiritual Lessons",
            "The book highlights love, mutual affection, commitment, faithfulness, admiration, and the value of a loving relationship. It teaches readers to appreciate love without treating it carelessly. Its poetry has also been interpreted by some readers as reflecting the relationship between God and His people.");

    addSection("What to Understand Before Reading",
            "Song of Solomon uses poetic expressions, symbolic images, and repeated descriptions of love. It should be read as biblical poetry rather than as a continuous story or a list of instructions. Pay attention to the voices of the speakers and the recurring emphasis on affection, commitment, and the value of love.");
}

private void showIsaiahIntroduction() {

    addSection("Historical Background and Setting",
            "Isaiah takes place during a period of political uncertainty and spiritual decline in Judah and the surrounding nations. The prophet ministers during the reigns of several kings of Judah, when the Assyrian Empire becomes a major threat. The book addresses the sins of God's people, warns of judgment, and also gives messages of hope, restoration, and future deliverance.");

    addSection("Main Characters and Important People",
            "Isaiah is the prophet whose ministry and messages form the centre of the book. Important kings include Uzziah, Jotham, Ahaz, and Hezekiah. Other people include Isaiah's sons, Shear-jashub and Maher-shalal-hash-baz, and political leaders and foreign rulers such as the king of Assyria and Cyrus, who is mentioned in the later chapters.");

    addSection("Events and Narratives",
            "Isaiah 1–5 presents Judah's spiritual condition, warnings of judgment, and visions of future restoration. Chapter 6 describes Isaiah's vision of God's holiness and his calling as a prophet. Chapters 7–12 address the political crisis during Ahaz's reign and contain important promises concerning the coming ruler and God's salvation. Chapters 13–23 contain messages concerning various nations. Chapters 24–27 describe judgment and hope on a wider scale. Chapters 28–35 warn against false security and human alliances while pointing towards God's deliverance. Chapters 36–39 recount the Assyrian threat against Jerusalem, Hezekiah's prayer and recovery, and the visit of Babylonian representatives. Chapters 40–48 offer comfort and proclaim God's sovereignty and the promise of deliverance from exile. Chapters 49–57 describe the Lord's servant, salvation, and the call to righteous living. Chapters 58–66 address true worship, justice, restoration, and the hope of new heavens and a new earth.");

    addSection("Main Themes and Spiritual Lessons",
            "Isaiah highlights God's holiness, justice, mercy, sovereignty, judgment, and salvation. It calls people away from empty religious practices towards genuine righteousness and obedience. The book also contains important promises about the Messiah, God's servant, forgiveness, restoration, and hope for the nations.");

    addSection("What to Understand Before Reading",
            "Isaiah contains prophecy, poetry, warnings, historical accounts, and promises of restoration. Its messages address both the immediate circumstances of Judah and future events. Pay attention to the historical setting, the repeated call to trust God, and the promises of salvation and restoration throughout the book.");
}
    
private void showJeremiahIntroduction() {

    addSection("Historical Background and Setting",
            "Jeremiah is set during the final years of the kingdom of Judah, a period marked by political instability, idolatry, injustice, and growing threats from foreign empires. The prophet's ministry takes place as Babylon becomes powerful and eventually conquers Jerusalem. The book records warnings before the destruction of the city and messages of hope beyond the coming judgment.");

    addSection("Main Characters and Important People",
            "Jeremiah is the prophet who delivers God's messages to Judah. Baruch serves as his scribe and records his words. Other important people include King Josiah, Jehoiakim, Zedekiah, the priest Pashhur, the prophet Hananiah, Ebed-melech, and Nebuchadnezzar, king of Babylon.");

    addSection("Events and Narratives",
            "Jeremiah 1 describes the prophet's calling. Chapters 2–6 present warnings about Judah's unfaithfulness and coming judgment. Chapters 7–10 challenge false confidence in the temple and call the people to repentance. Chapters 11–20 record opposition against Jeremiah and his personal struggles. Chapters 21–29 contain messages to Judah's kings and people, including the warning of Babylonian rule and the letter to the exiles. Chapters 30–33 offer promises of restoration, hope, and a new covenant. Chapters 34–38 describe the final period of Jerusalem before its fall and Jeremiah's imprisonment. Chapters 39–45 record Jerusalem's capture, the events following the destruction, and the departure of some people to Egypt. Chapters 46–51 contain messages concerning foreign nations, while chapter 52 records the fall of Jerusalem and the exile.");

    addSection("Main Themes and Spiritual Lessons",
            "Jeremiah highlights repentance, obedience, judgment, faithfulness, and hope. It warns against empty religious practices and trusting in political alliances instead of God. It also reveals God's grief over persistent rebellion and His promise to restore His people and establish a new covenant.");

    addSection("What to Understand Before Reading",
            "Jeremiah contains prophecies, historical accounts, symbolic actions, prayers, and personal reflections. Its messages are not always arranged in strict chronological order. Pay attention to the warnings given to Judah, the prophet's experiences, and the promises of restoration that appear throughout the book.");
}

private void showLamentationsIntroduction() {

    addSection("Historical Background and Setting",
            "Lamentations is a collection of poems expressing grief over the destruction of Jerusalem by the Babylonians. The city and its temple have been devastated, many people have died or been taken into exile, and those remaining face suffering and uncertainty. The poems give voice to the sorrow of a community experiencing the consequences of national rebellion and judgment.");

    addSection("Main Characters and Important People",
            "The book does not follow a conventional cast of characters. Its main voices include a grieving observer, the personified city of Jerusalem, and the suffering community. God is addressed throughout the poems as the one whose judgment has come upon the city and from whom mercy and hope are still sought.");

    addSection("Events and Narratives",
            "Lamentations contains five poems rather than a continuous story. Chapter 1 describes Jerusalem's loneliness and suffering after its destruction. Chapter 2 reflects on God's judgment against the city and the devastation of its people and sanctuary. Chapter 3 presents an individual voice of suffering that also expresses hope in God's mercy and faithfulness. Chapter 4 contrasts Jerusalem's former glory with the terrible conditions following the siege. Chapter 5 is a communal prayer asking God to remember His people and restore them.");

    addSection("Main Themes and Spiritual Lessons",
            "The book explores grief, repentance, suffering, God's justice, mercy, and hope. It teaches that sorrow can be expressed honestly before God. Even in deep distress, readers are reminded of God's faithfulness and the possibility of seeking His compassion.");

    addSection("What to Understand Before Reading",
            "Lamentations should be read as poetry of mourning following Jerusalem's destruction, not as a chronological history. Its language is emotional and sometimes intense because it expresses the suffering of a devastated community. Notice how the poems move between grief, confession, recognition of God's justice, and appeals for mercy.");
}

private void showEzekielIntroduction() {

    addSection("Historical Background and Setting",
            "Ezekiel takes place during the Babylonian exile. The prophet belongs to the community of Jewish exiles and receives visions and messages from God while living in Babylon. The book first addresses the coming destruction of Jerusalem and later turns towards the restoration of God's people and the renewal of their worship.");

    addSection("Main Characters and Important People",
            "Ezekiel is the prophet through whom the messages and visions are delivered. Other important people include the elders of the exiled community, the people of Judah and Jerusalem, the leaders of Israel, and the nations addressed in the prophecies. The book also uses symbolic figures such as the watchman and the shepherds of Israel.");

    addSection("Events and Narratives",
            "Ezekiel 1–3 describes the prophet's extraordinary vision of God's glory and his calling as a watchman. Chapters 4–7 contain symbolic actions and warnings of Jerusalem's coming judgment. Chapters 8–11 reveal the corruption of worship in Jerusalem and a vision of God's glory departing from the temple. Chapters 12–24 present further warnings and explanations of Judah's unfaithfulness. Chapters 25–32 contain prophecies against surrounding nations. Chapters 33–39 turn towards hope, including the vision of the valley of dry bones, promises of a renewed people, and the prophecy concerning Gog. Chapters 40–48 describe a vision of a restored temple, renewed worship, and the future arrangement of the land.");

    addSection("Main Themes and Spiritual Lessons",
            "Ezekiel highlights God's holiness, glory, justice, personal responsibility, repentance, and restoration. It teaches that God's people must not treat worship carelessly or rely on outward religious identity while living in disobedience. The promises of a new heart and renewed spirit emphasise the need for inward transformation.");

    addSection("What to Understand Before Reading",
            "Ezekiel contains visions, symbolic actions, prophecies, and detailed descriptions that may require careful reading. Some images are symbolic rather than ordinary historical scenes. Follow the movement from judgment to restoration, and pay attention to the repeated emphasis on God's glory and holiness.");
}

private void showDanielIntroduction() {

    addSection("Historical Background and Setting",
            "Daniel is set during the Babylonian exile, when young people from Judah are taken into the service of foreign kings. The book describes life under Babylonian and Persian rule and presents visions concerning earthly kingdoms, future events, God's sovereignty, and the final establishment of His kingdom.");

    addSection("Main Characters and Important People",
            "Daniel is the central figure, serving in the royal courts while remaining faithful to God. His companions Hananiah, Mishael, and Azariah, also known as Shadrach, Meshach, and Abednego, stand with him in several important events. Other figures include Nebuchadnezzar, Belshazzar, Darius, and the angelic messenger Gabriel.");

    addSection("Events and Narratives",
            "Daniel 1 describes the young exiles' arrival in Babylon and their decision to remain faithful to God's instructions. Chapters 2–4 record Nebuchadnezzar's dream of the great image, the fiery furnace, and the king's humbling experience. Chapter 5 describes the writing on the wall and the fall of Babylon. Chapter 6 records Daniel's faithfulness and his deliverance from the lions' den. Chapters 7–12 contain visions concerning successive kingdoms, conflict, judgment, God's people, and future deliverance.");

    addSection("Main Themes and Spiritual Lessons",
            "Daniel emphasises faithfulness, courage, prayer, wisdom, integrity, and God's sovereignty over human kingdoms. It teaches that believers can remain committed to God even under pressure and that earthly rulers and empires are temporary. The visions also offer hope that God's kingdom will ultimately prevail.");

    addSection("What to Understand Before Reading",
            "Daniel has two broad parts: historical accounts in chapters 1–6 and prophetic visions in chapters 7–12. The visions use symbolic language and describe kingdoms and events in ways that have received different interpretations. Read carefully, distinguish the historical accounts from the visions, and keep the central message of God's sovereignty in view.");
}

private void showHoseaIntroduction() {

    addSection("Historical Background and Setting",
            "Hosea is set during a period of spiritual decline in the northern kingdom of Israel. The nation experiences political instability, idolatry, injustice, and unfaithfulness to God. The prophet's messages expose Israel's rebellion while revealing God's continuing concern and desire for His people to return to Him.");

    addSection("Main Characters and Important People",
            "Hosea is the prophet whose life and messages form the centre of the book. Gomer, his wife, appears in the symbolic family account that introduces the message. Their children are also given names with prophetic significance. The northern kingdom of Israel, often called Ephraim, is the main community addressed, while Judah is mentioned in several passages.");

    addSection("Events and Narratives",
            "Hosea 1–3 describes the prophet's family life as a sign of Israel's unfaithfulness and God's continuing love. Chapters 4–7 expose the people's lack of knowledge of God, corrupt worship, dishonesty, and political instability. Chapters 8–10 warn of judgment because Israel has trusted idols and foreign powers. Chapters 11–13 describe God's compassion towards Israel alongside warnings about persistent rebellion. Chapter 14 concludes with a call to repentance and a promise of healing and restoration for those who return to God.");

    addSection("Main Themes and Spiritual Lessons",
            "Hosea highlights God's steadfast love, covenant faithfulness, repentance, forgiveness, and the consequences of idolatry. It portrays sin as a betrayal of the relationship between God and His people. The book also demonstrates that God's desire is not merely punishment but the restoration of those who sincerely return to Him.");

    addSection("What to Understand Before Reading",
            "Hosea uses marriage and family relationships as symbolic pictures of God's relationship with Israel. Its language can be emotional and direct because it confronts serious spiritual unfaithfulness. Pay attention to the contrast between Israel's rebellion and God's enduring compassion, especially in the final call to return to Him.");
}
    
private void showJoelIntroduction() {

    addSection("Historical Background and Setting",
            "Joel addresses the people of Judah during a time of severe devastation caused by a locust plague. The disaster affects crops, vineyards, and the land's food supply, disrupting ordinary life and worship. The prophet uses this crisis to call the people to repentance and warn about the coming Day of the Lord.");

    addSection("Main Characters and Important People",
            "Joel is the prophet who delivers the message. The people of Judah, including priests and elders, are called to respond to the crisis through repentance and renewed devotion to God. The book also refers to the nations, God's people, and those who will receive His Spirit.");

    addSection("Events and Narratives",
            "Joel 1 describes the devastation caused by the locusts and calls the priests and people to mourn and seek God. Joel 2 warns about the Day of the Lord and calls the nation to return to God with sincere hearts. It also contains promises of restoration and the outpouring of God's Spirit upon all kinds of people. Joel 3 describes God's judgment upon the nations and the future restoration and security of Judah and Jerusalem.");

    addSection("Main Themes and Spiritual Lessons",
            "Joel highlights repentance, God's mercy, judgment, restoration, and the Day of the Lord. It teaches that outward expressions of religion must be accompanied by genuine inward change. It also contains an important promise concerning the outpouring of God's Spirit.");

    addSection("What to Understand Before Reading",
            "Joel uses the locust disaster as both a real crisis and an illustration of coming judgment. The Day of the Lord is a major theme throughout the book. Pay attention to the call to return to God, the promise of His Spirit, and the contrast between judgment and restoration.");
}

private void showAmosIntroduction() {

    addSection("Historical Background and Setting",
            "Amos addresses Israel during a period of prosperity and political stability, especially in the northern kingdom. Despite outward success, the society is marked by injustice, oppression of the poor, corruption, and religious hypocrisy. Amos comes from Judah but delivers God's warnings to the northern kingdom, particularly around Bethel and Samaria.");

    addSection("Main Characters and Important People",
            "Amos is the prophet who delivers the messages, although he describes himself as a herdsman and a gatherer of sycamore fruit rather than a professional prophet. Other important figures include Amaziah, the priest of Bethel, and Jeroboam II, king of Israel. The people of Israel and the surrounding nations are also central to the messages.");

    addSection("Events and Narratives",
            "Amos 1–2 announces judgment against surrounding nations and then against Judah and Israel, exposing their wrongdoing. Chapters 3–6 explain why Israel faces judgment, condemning injustice, false security, and empty worship. Chapters 7–9 contain five visions of judgment, including the plumb line, the basket of summer fruit, and the vision of the Lord beside the altar. These chapters also describe the conflict between Amos and Amaziah. The book concludes with a promise that God will restore His people and rebuild what has fallen.");

    addSection("Main Themes and Spiritual Lessons",
            "Amos emphasises justice, righteousness, accountability, sincere worship, and God's concern for the poor and oppressed. It warns that religious activities cannot replace obedience and righteous living. It also shows that privilege and prosperity do not excuse wrongdoing.");

    addSection("What to Understand Before Reading",
            "Amos is strongly concerned with social injustice and the difference between outward religion and genuine obedience. Its messages move from judgments against different nations to a direct confrontation of Israel's sins. Pay attention to the repeated calls for justice and righteousness.");
}

private void showObadiahIntroduction() {

    addSection("Historical Background and Setting",
            "Obadiah addresses Edom, a nation whose people were related to Israel through Esau, the brother of Jacob. The book condemns Edom for its pride and hostility towards Judah, particularly its behaviour during Jerusalem's time of disaster. It announces that Edom will face judgment and that God's justice will ultimately prevail.");

    addSection("Main Characters and Important People",
            "The prophet Obadiah delivers the message, while Edom and Judah are the main nations addressed. Esau and Jacob are important ancestral figures because their family relationship helps explain the historical connection between the two nations. God is presented as the judge of the nations and the restorer of His people.");

    addSection("Events and Narratives",
            "Obadiah is a single-chapter prophetic book. Verses 1–9 announce judgment against Edom because of its pride and false sense of security. Verses 10–14 explain Edom's wrongdoing against Jacob's descendants, including its failure to help Judah during its suffering and its participation in the disaster. Verses 15–16 announce the coming Day of the Lord against the nations. Verses 17–21 promise deliverance for God's people, the restoration of their inheritance, and the establishment of the Lord's kingdom.");

    addSection("Main Themes and Spiritual Lessons",
            "Obadiah highlights pride, justice, accountability, brotherhood, and God's sovereignty over nations. It warns against taking advantage of others during their suffering and teaches that arrogance and cruelty have consequences. It also offers hope that God will defend His people and establish His kingdom.");

    addSection("What to Understand Before Reading",
            "Obadiah is the shortest book in the Old Testament. Understanding the relationship between Jacob and Esau helps explain the conflict between Israel and Edom. Read the book as a warning against pride, hostility, and refusing to show compassion when others are in trouble.");
}

private void showJonahIntroduction() {

    addSection("Historical Background and Setting",
            "Jonah describes God's command to send a prophet to Nineveh, an important city of Assyria. Nineveh was associated with a powerful foreign nation that posed a threat to Israel. The story explores God's concern for people beyond Israel and the prophet's struggle to accept God's compassion towards them.");

    addSection("Main Characters and Important People",
            "Jonah is the prophet who receives God's command but initially attempts to escape his assignment. The sailors aboard the ship show concern during the storm. The people of Nineveh, including their king, respond to Jonah's warning with repentance. God is central to the story, directing events and teaching Jonah about mercy.");

    addSection("Events and Narratives",
            "Jonah 1 describes Jonah's attempt to flee from God's command, the storm at sea, and his being thrown overboard before the sea becomes calm. Jonah 2 records his prayer from inside the great fish and his deliverance. Jonah 3 describes his journey to Nineveh, his warning to the city, and the people's repentance. Jonah 4 reveals Jonah's anger when God shows mercy to Nineveh and uses a plant to teach him about compassion.");

    addSection("Main Themes and Spiritual Lessons",
            "Jonah highlights obedience, repentance, mercy, compassion, and God's concern for all people. It shows that God's grace is not limited to one nation and challenges prejudice and unwillingness to forgive. It also teaches that people may obey outwardly while still needing their attitudes and understanding to change.");

    addSection("What to Understand Before Reading",
            "Jonah is a prophetic narrative rather than a collection of long prophetic speeches. The story focuses not only on Nineveh's repentance but also on Jonah's attitude towards God's mercy. Pay attention to the contrast between the prophet's response and God's compassion.");
}

private void showMicahIntroduction() {

    addSection("Historical Background and Setting",
            "Micah addresses the kingdoms of Israel and Judah during a period of political instability, injustice, corruption, and religious unfaithfulness. The prophet speaks against leaders who exploit the people and communities that neglect God's instructions. His messages include warnings of judgment as well as promises of future restoration and hope.");

    addSection("Main Characters and Important People",
            "Micah is the prophet whose messages form the book. The leaders, rulers, priests, and false prophets of Israel and Judah are important because their conduct is repeatedly challenged. Jerusalem, Samaria, and Bethlehem are significant locations in the prophecies. The promised ruler from Bethlehem is an important figure in the book's message of hope.");

    addSection("Events and Narratives",
            "Micah 1–2 announces judgment against Samaria and Jerusalem and condemns oppression, greed, and the seizure of people's property. Chapters 3–5 confront corrupt leaders and false prophets, describe the coming destruction of Jerusalem, and offer promises of future restoration. These chapters also contain the promise of a ruler who will come from Bethlehem. Chapters 6–7 present God's case against His people, explain what He requires of them, condemn injustice and corruption, and conclude with a confession of trust in God's mercy and forgiveness.");

    addSection("Main Themes and Spiritual Lessons",
            "Micah emphasises justice, mercy, humility, faithfulness, repentance, and hope. It teaches that God desires more than outward religious activity; He calls His people to act justly, love mercy, and walk humbly with Him. The book also promises restoration and points towards a future ruler who will bring peace.");

    addSection("What to Understand Before Reading",
            "Micah combines strong warnings against injustice with promises of hope and restoration. Its messages address both the immediate behaviour of Israel and Judah and God's future purposes. Pay attention to the repeated concern for the poor, the criticism of corrupt leadership, and the instruction about what God requires of His people.");
}
    
private void showNahumIntroduction() {

    addSection("Historical Background and Setting",
            "Nahum addresses Nineveh, the capital of the Assyrian Empire. Assyria had become a powerful and feared nation, known for its military cruelty and oppression of other peoples. The book announces Nineveh's coming destruction and offers comfort to Judah, which had experienced oppression under Assyrian power.");

    addSection("Main Characters and Important People",
            "Nahum is the prophet who delivers the message concerning Nineveh. The people of Nineveh and the Assyrian Empire are the main subjects of the prophecy. Judah is also important because the announcement of Nineveh's fall brings reassurance to God's people.");

    addSection("Events and Narratives",
            "Nahum 1 introduces God's power, justice, and judgment against His enemies while offering comfort to those who trust Him. Nahum 2 describes the coming attack against Nineveh, the city's defeat, and the collapse of its strength. Nahum 3 explains the reasons for Nineveh's judgment, including violence, deception, cruelty, and oppression, and declares that its destruction will bring no lasting sympathy from the nations.");

    addSection("Main Themes and Spiritual Lessons",
            "Nahum highlights God's justice, power, patience, and judgment against cruelty and oppression. It teaches that no empire or human power is beyond God's authority. It also reminds readers that God sees injustice and provides comfort to those who suffer under it.");

    addSection("What to Understand Before Reading",
            "Nahum is a prophecy of judgment against Nineveh, not a continuous historical narrative. Understanding Assyria's cruelty and its relationship with Judah helps explain the message. Notice the contrast between God's judgment against oppression and His protection of those who trust Him.");
}

private void showHabakkukIntroduction() {

    addSection("Historical Background and Setting",
            "Habakkuk takes place during a period of injustice, violence, and spiritual decline in Judah. The prophet is troubled by the wrongdoing he sees among his own people and by the announcement that the Babylonians will be used as an instrument of judgment. The book explores difficult questions about God's justice and the behaviour of powerful nations.");

    addSection("Main Characters and Important People",
            "Habakkuk is the prophet who brings his questions and concerns before God. God responds to his questions and reveals His purposes. The people of Judah and the Babylonians are important to the message, although the book focuses mainly on the conversation between the prophet and God.");

    addSection("Events and Narratives",
            "Habakkuk 1 records the prophet's complaint about violence and injustice in Judah and God's response that the Babylonians will bring judgment. The prophet then questions how God can use a nation that is even more wicked than Judah. Habakkuk 2 records God's response, calling the prophet to wait faithfully and announcing judgment against the pride, greed, violence, and exploitation of the wicked. Habakkuk 3 is a prayer and song in which the prophet remembers God's power and declares his determination to rejoice in God even during hardship.");

    addSection("Main Themes and Spiritual Lessons",
            "Habakkuk explores faith, justice, patience, prayer, and trust in God's sovereignty. It teaches that believers can bring difficult questions before God while continuing to trust Him. The declaration that the just shall live by faith is one of its central messages.");

    addSection("What to Understand Before Reading",
            "Habakkuk is structured around questions, divine responses, and a concluding prayer. The prophet does not hide his confusion but seeks understanding from God. Pay attention to the movement from questioning to faith and to the importance of waiting patiently for God's purposes.");
}

private void showZephaniahIntroduction() {

    addSection("Historical Background and Setting",
            "Zephaniah speaks during the reign of King Josiah in Judah, when the nation is facing the effects of idolatry, corruption, and spiritual unfaithfulness. Although religious reforms take place during this period, the prophet warns that judgment is still coming because of the people's wrongdoing. His message also extends to surrounding nations.");

    addSection("Main Characters and Important People",
            "Zephaniah is the prophet who delivers the message. King Josiah is the ruler during the period of his ministry. The people of Judah, Jerusalem's leaders, religious officials, and surrounding nations are addressed throughout the prophecy. God is presented as the judge who will also restore a faithful people.");

    addSection("Events and Narratives",
            "Zephaniah 1 announces the coming Day of the Lord and warns Judah about idolatry, corruption, and false security. Chapter 2 calls the people to seek the Lord and announces judgment against surrounding nations, including Philistia, Moab, Ammon, Cush, and Assyria. Chapter 3 condemns the corruption of Jerusalem's leaders and religious authorities, but concludes with promises of purification, restoration, God's presence, and joy among His people.");

    addSection("Main Themes and Spiritual Lessons",
            "Zephaniah highlights the Day of the Lord, judgment, repentance, humility, and restoration. It teaches that outward religious identity cannot replace sincere obedience. It also offers hope that God will preserve and restore a humble people who seek Him.");

    addSection("What to Understand Before Reading",
            "The Day of the Lord is the central theme of Zephaniah. The book moves from warnings of judgment to promises of restoration. Notice the repeated call to seek righteousness and humility, and the assurance that God can bring joy and renewal after judgment.");
}

private void showHaggaiIntroduction() {

    addSection("Historical Background and Setting",
            "Haggai takes place after the Jewish exiles have begun returning from Babylon to Jerusalem. Although the foundation of the temple had been laid, rebuilding had stopped because of opposition and the people's misplaced priorities. The prophet speaks to encourage the community to resume the work and restore the centre of their worship.");

    addSection("Main Characters and Important People",
            "Haggai is the prophet who delivers God's messages. Zerubbabel serves as governor of Judah, while Joshua, the son of Josedech, serves as high priest. The returned exiles and their leaders are called to take responsibility for rebuilding the temple.");

    addSection("Events and Narratives",
            "Haggai 1 records God's challenge to the people for concentrating on their own houses while the temple remains unfinished. Zerubbabel, Joshua, and the people respond by beginning the work again. Haggai 2 contains further messages of encouragement, including the promise of God's presence, a comparison with the former glory of the temple, instructions concerning holiness, and a message to Zerubbabel concerning God's future purposes.");

    addSection("Main Themes and Spiritual Lessons",
            "Haggai highlights obedience, priorities, perseverance, encouragement, and the importance of placing God's work first. It teaches that people should examine their priorities and respond faithfully when God calls them to action. It also reminds the community that God's presence is more important than outward appearances.");

    addSection("What to Understand Before Reading",
            "Haggai is a short prophetic book containing four main messages delivered during the temple rebuilding period. Understanding the return from exile and the role of Zerubbabel and Joshua helps explain the message. Pay attention to how the prophet challenges the people's priorities and encourages them to continue the work.");
}

private void showZechariahIntroduction() {

    addSection("Historical Background and Setting",
            "Zechariah takes place after the return of Jewish exiles from Babylon, when the community is rebuilding Jerusalem and the temple. The people face discouragement and uncertainty about their future. The prophet encourages them to return to God, continue the rebuilding work, and look forward to God's promises concerning Jerusalem and His coming King.");

    addSection("Main Characters and Important People",
            "Zechariah is the prophet who receives and delivers the visions and messages. Zerubbabel is the governor involved in rebuilding the temple, while Joshua serves as high priest. Haggai is another prophet ministering during the same general period. Jerusalem, Judah, surrounding nations, and the promised future King are important to the book's message.");

    addSection("Events and Narratives",
            "Zechariah 1–6 records a series of visions concerning Jerusalem's restoration, God's protection, the removal of sin, and the future leadership of His people. Chapter 7 addresses questions about fasting and challenges the people to practise justice and mercy. Chapter 8 promises restoration, peace, and renewed life in Jerusalem. Chapters 9–11 contain prophecies concerning surrounding nations, the coming King, and the rejection of the true shepherd. Chapters 12–14 describe future conflict involving Jerusalem, repentance, cleansing, the Lord's victory, and His reign over the earth.");

    addSection("Main Themes and Spiritual Lessons",
            "Zechariah highlights repentance, restoration, God's presence, faithful service, hope, and the coming of God's appointed King. It teaches that God's work is accomplished by His Spirit and not merely through human strength. It also encourages believers to remain faithful while looking towards God's promises.");

    addSection("What to Understand Before Reading",
            "Zechariah contains symbolic visions, prophetic messages, and promises concerning both the immediate restoration of Jerusalem and future events. Some passages are interpreted differently by biblical readers. Read carefully, paying attention to the original rebuilding context, the calls to righteous living, and the promises concerning God's coming King.");
        }
    private void showMalachiIntroduction() {

    addSection("Historical Background and Setting",
            "Malachi is set in the period after the Jewish people returned from exile and rebuilt the temple in Jerusalem. Although worship had been restored, the people and their leaders had become careless in their relationship with God. The book addresses spiritual neglect, corrupt priesthood, and the need for genuine faithfulness.");

    addSection("Important People",
            "Malachi, the prophet delivering God's message; the priests, who were responsible for leading worship; and the people of Judah, whose conduct and attitudes were being challenged.");

    addSection("Narrative of Events",
            "Chapters 1–2 challenge the people's dishonour towards God, especially through careless offerings and the failure of the priests to teach faithfully. The book also addresses unfaithfulness in family and community relationships. Chapter 3 announces God's coming messenger, calls the people to return to Him, and speaks of judgment and purification. Chapter 4 looks ahead to the day of the Lord, when evil will be judged and those who honour God will experience His righteousness.");

    addSection("Main Themes and Spiritual Lessons",
            "True worship, faithfulness, respect for God, spiritual responsibility, repentance, justice, and the promise of God's coming judgment and restoration.");

    addSection("What to Understand Before Reading",
            "Malachi is the final book of the Old Testament. Its message confronts religious hypocrisy and reminds readers that outward worship must be accompanied by sincere obedience. It also prepares the reader for the New Testament message about God's promised messenger.");
}

private void showMatthewIntroduction() {

    addSection("Historical Background and Setting",
            "Matthew presents the life and ministry of Jesus within the Jewish world of the first century. The people were familiar with the Law, the Prophets, and the expectation of a promised Messiah. The book frequently connects the events of Jesus' life with Old Testament promises.");

    addSection("Important People",
            "Jesus Christ, the central figure; Mary and Joseph; John the Baptist; the twelve disciples, including Peter; religious leaders such as the Pharisees and Sadducees; and other people who encounter Jesus during His ministry.");

    addSection("Narrative of Events",
            "Chapters 1–2 describe Jesus' genealogy, birth, visit of the wise men, and the family's escape to Egypt. Chapters 3–4 introduce John the Baptist, Jesus' baptism, temptation, and the beginning of His ministry. Chapters 5–7 contain the Sermon on the Mount. Chapters 8–20 record Jesus' miracles, teachings, parables, and growing conflict with religious leaders. Chapters 21–25 describe His entry into Jerusalem, teachings about judgment, and warnings about being prepared. Chapters 26–28 recount His final meal with the disciples, arrest, crucifixion, resurrection, and command to make disciples of all nations.");

    addSection("Main Themes and Spiritual Lessons",
            "Jesus as the promised Messiah and King, the Kingdom of Heaven, fulfilment of Scripture, righteousness, forgiveness, faith, discipleship, and the importance of living according to God's will.");

    addSection("What to Understand Before Reading",
            "Matthew repeatedly refers to the Old Testament to show how Jesus fulfils God's promises. Pay attention to Jesus' teachings about the Kingdom of Heaven and how He calls His followers to practise genuine righteousness, not merely outward religion.");
}

private void showMarkIntroduction() {

    addSection("Historical Background and Setting",
            "Mark presents Jesus' ministry in the setting of first-century Jewish life under Roman rule. The book gives a fast-moving account of Jesus' actions, teachings, miracles, suffering, and resurrection. It places particular emphasis on what Jesus did and the authority with which He served.");

    addSection("Important People",
            "Jesus Christ; John the Baptist; the twelve disciples, especially Peter; religious leaders who opposed Jesus; Pontius Pilate; and the women who followed Jesus and witnessed the events surrounding His resurrection.");

    addSection("Narrative of Events",
            "Chapter 1 introduces John the Baptist, Jesus' baptism, temptation, and the beginning of His ministry. Chapters 2–8 describe His teachings, healings, miracles, and growing opposition. Chapters 8–10 focus strongly on Jesus' identity, His prediction of suffering, and the cost of following Him. Chapters 11–13 describe His entry into Jerusalem, confrontation with religious authorities, and teaching about future events. Chapters 14–16 recount His arrest, trial, crucifixion, burial, and resurrection.");

    addSection("Main Themes and Spiritual Lessons",
            "Jesus' authority, servant leadership, faith, discipleship, sacrifice, the cost of following Christ, and the significance of His death and resurrection.");

    addSection("What to Understand Before Reading",
            "Mark is the shortest of the four Gospels and moves quickly from one event to another. Notice how Jesus demonstrates His authority through His words and actions, while teaching His disciples that following Him involves humility and service.");
}

private void showLukeIntroduction() {

    addSection("Historical Background and Setting",
            "Luke presents an orderly account of Jesus' life and ministry within the historical setting of the Roman Empire. It gives attention to the people, places, and events surrounding Jesus' birth and public ministry. The book also highlights God's concern for people from different backgrounds and circumstances.");

    addSection("Important People",
            "Jesus Christ; Mary and Joseph; Zechariah and Elizabeth; John the Baptist; the twelve disciples; religious leaders; and individuals who encounter Jesus, including the Samaritan, the tax collector Zacchaeus, and the repentant criminal at the cross.");

    addSection("Narrative of Events",
            "Chapters 1–2 describe the announcements of the births of John the Baptist and Jesus, followed by Jesus' birth and childhood. Chapters 3–4 cover John's ministry, Jesus' baptism, temptation, and the beginning of His public work. Chapters 5–9 record His calling of disciples, miracles, teachings, and growing recognition of His identity. Chapters 9–19 follow Jesus' journey towards Jerusalem, including parables such as the Good Samaritan and the Prodigal Son. Chapters 20–21 describe His teaching in Jerusalem. Chapters 22–24 recount His final meal, arrest, trial, crucifixion, resurrection, and ascension.");

    addSection("Main Themes and Spiritual Lessons",
            "Salvation, compassion, prayer, forgiveness, the work of the Holy Spirit, concern for the poor and overlooked, repentance, and God's love for all people.");

    addSection("What to Understand Before Reading",
            "Luke gives special attention to the human experiences surrounding Jesus' ministry and to people who were often overlooked. Notice how Jesus welcomes sinners, shows compassion, teaches through parables, and offers salvation.");
}

private void showJohnIntroduction() {

    addSection("Historical Background and Setting",
            "John presents Jesus' ministry in the Jewish and wider Mediterranean world of the first century. Unlike the other three Gospels, it places particular emphasis on explaining who Jesus is and the significance of believing in Him. Its account includes selected signs, conversations, and teachings that reveal Jesus' identity.");

    addSection("Important People",
            "Jesus Christ; John the Baptist; the disciples, including Peter, Thomas, and Philip; Mary and Martha; Lazarus; Nicodemus; the Samaritan woman; and other people whose encounters with Jesus reveal different responses to Him.");

    addSection("Narrative of Events",
            "Chapter 1 introduces Jesus as the Word who became flesh and records the calling of the first disciples. Chapters 2–4 describe His first sign at Cana, the cleansing of the temple, His conversation with Nicodemus, and His encounter with the Samaritan woman. Chapters 5–10 record signs and teachings that reveal His authority and identity, including the healing of the sick man and the raising of Lazarus in chapter 11. Chapters 11–12 lead towards His final days in Jerusalem. Chapters 13–17 contain His final teachings to the disciples and His prayer for them. Chapters 18–19 describe His arrest, trial, and crucifixion. Chapters 20–21 record His resurrection appearances and the restoration of Peter.");

    addSection("Main Themes and Spiritual Lessons",
            "Jesus as the Son of God, eternal life, faith, love, truth, the Holy Spirit, spiritual rebirth, unity among believers, and the importance of believing in Christ.");

    addSection("What to Understand Before Reading",
            "John explains the meaning behind Jesus' signs and teachings. Watch for the repeated statements about believing, life, light, truth, and love. The book itself explains that its purpose is to lead readers to believe that Jesus is the Christ, the Son of God.");
}
    private void showActsIntroduction() {

    addSection("Historical Background and Setting",
            "Acts continues the account of Jesus' work through the Holy Spirit and His followers. It begins in Jerusalem and follows the spread of the Christian message through Judea, Samaria, and other parts of the Roman Empire. The early believers faced opposition, persecution, and challenges as the church grew.");

    addSection("Important People",
            "Jesus Christ; the apostles, especially Peter and John; Stephen; Philip; Saul, later known as Paul; Barnabas; James; Silas; Timothy; Priscilla and Aquila; and other early Christian believers.");

    addSection("Narrative of Events",
            "Chapter 1 records Jesus' ascension and the selection of Matthias. Chapter 2 describes the coming of the Holy Spirit at Pentecost and the growth of the church. Chapters 3–7 record the apostles' preaching, miracles, opposition, and the martyrdom of Stephen. Chapters 8–12 describe the spread of the message beyond Jerusalem, including Philip's ministry, Saul's conversion, Peter's ministry to Cornelius, and the church in Antioch. Chapters 13–20 follow Paul's missionary journeys and the establishment of churches in different regions. Chapters 21–28 recount Paul's arrest, trials, journey to Rome, and continued preaching there.");

    addSection("Main Themes and Spiritual Lessons",
            "The power of the Holy Spirit, Christian witness, prayer, courage, unity, the growth of the church, God's guidance, and the spread of the Gospel to all nations.");

    addSection("What to Understand Before Reading",
            "Acts connects the Gospels with the letters of the New Testament. It shows how the early church began and how the message of Jesus spread through ordinary believers and apostles. Pay attention to the work of the Holy Spirit and the different ways people responded to the Gospel.");
}

private void showRomansIntroduction() {

    addSection("Historical Background and Setting",
            "Romans is a letter addressed to Christians living in Rome, the centre of the Roman Empire. The Christian community included people from Jewish and Gentile backgrounds. The letter explains the Gospel and addresses questions about sin, salvation, faith, God's righteousness, and the relationship between Jewish and Gentile believers.");

    addSection("Important People",
            "Paul, the writer of the letter; the Christians in Rome; and several believers mentioned in chapter 16, including Phoebe, Priscilla, Aquila, and others who served the church.");

    addSection("Narrative of Events",
            "Romans is a teaching letter rather than a record of a sequence of historical events. Chapters 1–3 explain humanity's sinfulness and need for God's righteousness. Chapters 4–5 discuss justification through faith and the example of Abraham. Chapters 6–8 explain freedom from sin, life in Christ, and the work of the Holy Spirit. Chapters 9–11 discuss Israel, God's promises, and His mercy towards both Jews and Gentiles. Chapters 12–15 give practical instructions about Christian living, love, humility, obedience, and unity. Chapter 16 contains greetings and personal commendations.");

    addSection("Main Themes and Spiritual Lessons",
            "The righteousness of God, salvation by grace through faith, justification, forgiveness, freedom from sin, life in the Holy Spirit, Christian love, and unity among believers.");

    addSection("What to Understand Before Reading",
            "Romans presents a detailed explanation of the Christian faith. Read it carefully and notice how Paul connects humanity's need for salvation with God's grace through Jesus Christ. The practical instructions show how faith should influence everyday conduct.");
}

private void show1CorinthiansIntroduction() {

    addSection("Historical Background and Setting",
            "First Corinthians is addressed to the Christian church in Corinth, a major city known for trade, diversity, and various religious and cultural influences. The church was experiencing divisions, moral problems, disagreements, and confusion about spiritual gifts and Christian worship.");

    addSection("Important People",
            "Paul, the writer; the believers in Corinth; Chloe, whose household reported problems in the church; Apollos; Cephas, also known as Peter; and other Christian leaders mentioned in the letter.");

    addSection("Narrative of Events",
            "Chapters 1–4 address divisions in the church and explain the importance of unity in Christ. Chapters 5–6 confront immorality, disputes, and the need for holy living. Chapters 7–10 answer questions about marriage, food offered to idols, Christian freedom, and responsibility towards others. Chapters 11–14 discuss worship, the Lord's Supper, spiritual gifts, love, and orderly gatherings. Chapter 15 explains the resurrection of Christ and the future resurrection of believers. Chapter 16 gives practical instructions and greetings.");

    addSection("Main Themes and Spiritual Lessons",
            "Unity, holiness, Christian maturity, love, spiritual gifts, responsible freedom, orderly worship, and the resurrection of the dead.");

    addSection("What to Understand Before Reading",
            "The letter addresses real problems within a young church. It shows that spiritual gifts and knowledge are not substitutes for love, humility, and godly conduct. Pay particular attention to chapter 13, which explains the importance of love.");
}

private void show2CorinthiansIntroduction() {

    addSection("Historical Background and Setting",
            "Second Corinthians is another letter from Paul to the church in Corinth. It reflects a difficult relationship between Paul and some members of the church, including questions about his ministry and authority. Paul explains his conduct, expresses his concern for the believers, and encourages them to remain faithful.");

    addSection("Important People",
            "Paul, the writer; Timothy, his fellow worker; Titus, who brought encouraging news about the church; and the Christians in Corinth.");

    addSection("Narrative of Events",
            "Chapters 1–2 describe Paul's comfort in suffering, his concern for the church, and the importance of forgiveness. Chapters 3–5 explain the new covenant, the treasure of the Gospel, and the hope believers have in Christ. Chapters 6–7 encourage holiness and describe Paul's joy after receiving news of the Corinthians' repentance. Chapters 8–9 encourage generosity and giving to support other believers. Chapters 10–13 defend Paul's ministry, address criticism, and warn against false apostles and unfaithfulness.");

    addSection("Main Themes and Spiritual Lessons",
            "Comfort in suffering, forgiveness, sincerity, generosity, reconciliation, Christian service, spiritual strength through weakness, and faithfulness in ministry.");

    addSection("What to Understand Before Reading",
            "Paul writes openly about the challenges of Christian ministry and the difficulties he experienced. The letter teaches that God's strength is not limited by human weakness and that genuine ministry should be marked by sincerity, sacrifice, and love.");
}

private void showGalatiansIntroduction() {

    addSection("Historical Background and Setting",
            "Galatians is addressed to Christian communities in Galatia. Some teachers were persuading Gentile believers that they needed to follow certain Jewish requirements, particularly circumcision, in order to be fully accepted as God's people. Paul strongly defends salvation through faith in Jesus Christ.");

    addSection("Important People",
            "Paul, the writer; the Galatian believers; Peter, also called Cephas; James; Barnabas; and other believers involved in the early church.");

    addSection("Narrative of Events",
            "Chapters 1–2 explain Paul's calling and defend the Gospel he preached. Paul recounts his relationship with the apostles and his confrontation with Peter over conduct that contradicted the truth of the Gospel. Chapters 3–4 explain that believers are made right with God through faith, using Abraham and the promise of God as examples. Chapters 5–6 discuss Christian freedom, life through the Holy Spirit, the contrast between the works of the flesh and the fruit of the Spirit, and the responsibility to do good to others.");

    addSection("Main Themes and Spiritual Lessons",
            "Salvation through faith, grace, Christian freedom, the work of the Holy Spirit, spiritual maturity, and freedom from relying on religious rules for salvation.");

    addSection("What to Understand Before Reading",
            "Galatians emphasises that salvation is God's gift received through faith in Christ, not something earned through observing religious requirements. Christian freedom, however, is not permission to live selfishly; believers are called to serve one another in love and walk by the Spirit.");
}
    private void showEphesiansIntroduction() {

    addSection("Historical Background and Setting",
            "Ephesians is a letter addressed to believers in Ephesus, an important city in Asia Minor. The city was known for its trade and the worship of the goddess Artemis. The letter explains God's plan through Christ and the identity, unity, and responsibilities of the Church.");

    addSection("Important People",
            "Paul, the writer of the letter; the believers in Ephesus and the wider Christian community addressed; and Tychicus, who carried the letter and was expected to encourage the believers.");

    addSection("Narrative of Events",
            "Ephesians is a teaching letter rather than a chronological account of events. Chapters 1–3 explain God's plan of salvation, the blessings believers receive in Christ, salvation by grace through faith, and the unity of Jewish and Gentile believers. Chapters 4–6 explain how Christians should live in response to these truths. They address unity, spiritual maturity, honesty, love, family relationships, work, and the armour of God.");

    addSection("Main Themes and Spiritual Lessons",
            "Salvation by grace, identity in Christ, unity in the Church, spiritual growth, Christian conduct, love, and spiritual warfare.");

    addSection("What to Understand Before Reading",
            "The letter moves from explaining what God has done for believers to showing how they should live. Understand that Christian conduct is a response to God's grace, not a way of earning salvation. Pay attention to the repeated emphasis on unity in Christ.");
}

private void showPhilippiansIntroduction() {

    addSection("Historical Background and Setting",
            "Philippians is a letter from Paul to the Christian church in Philippi, a Roman colony in Macedonia. Paul had a special relationship with this church, which had supported his ministry. He writes while facing imprisonment, yet the letter is filled with encouragement, gratitude, and confidence in Christ.");

    addSection("Important People",
            "Paul and Timothy, who are associated with the letter; the believers in Philippi; Epaphroditus, who served Paul and brought assistance from the church; and Euodia and Syntyche, two believers encouraged to live in unity.");

    addSection("Narrative of Events",
            "Chapter 1 describes Paul's imprisonment, his joy that Christ is being preached, and his desire to honour Christ whether through life or death. Chapter 2 presents Christ's humility as an example and discusses the service of Timothy and Epaphroditus. Chapter 3 warns against confidence in religious status or human achievements and encourages believers to pursue Christ. Chapter 4 calls for unity, rejoicing, prayer, contentment, and gratitude for the Philippians' support.");

    addSection("Main Themes and Spiritual Lessons",
            "Joy in Christ, humility, unity, perseverance, prayer, contentment, faithful service, and confidence in God.");

    addSection("What to Understand Before Reading",
            "Paul writes about joy while experiencing imprisonment. The letter teaches that Christian joy does not depend entirely on comfortable circumstances. Notice how Christ's humility and example shape the way believers should treat one another.");
}

private void showColossiansIntroduction() {

    addSection("Historical Background and Setting",
            "Colossians is addressed to the Christian believers in Colossae, a city in Asia Minor. The church faced teachings that could distract believers from the sufficiency of Christ. Paul writes to establish the supremacy of Jesus and encourage the church to remain firmly rooted in Him.");

    addSection("Important People",
            "Paul and Timothy, who are associated with the letter; the believers in Colossae; Epaphras, who brought Paul news about the church; Tychicus, who carried the letter; and Onesimus, who is also mentioned.");

    addSection("Narrative of Events",
            "Chapters 1–2 explain Christ's supremacy over creation and the Church, the reconciliation made through His death, and the need to remain rooted in Him. Paul warns against teachings and practices that draw believers away from Christ. Chapters 3–4 describe the new life believers should live, including compassion, forgiveness, love, family responsibilities, prayer, and wise conduct towards outsiders. The letter ends with greetings and instructions concerning its delivery.");

    addSection("Main Themes and Spiritual Lessons",
            "The supremacy and sufficiency of Christ, spiritual maturity, reconciliation, new life, holiness, love, and perseverance in the truth.");

    addSection("What to Understand Before Reading",
            "Colossians repeatedly points believers back to Jesus as sufficient and supreme. The letter warns against allowing human traditions or other teachings to replace the truth of Christ. Notice how a believer's new identity should influence everyday life.");
}

private void show1ThessaloniansIntroduction() {

    addSection("Historical Background and Setting",
            "First Thessalonians is addressed to the young Christian church in Thessalonica, a city in Macedonia. The believers had received the Gospel during Paul's missionary work but faced opposition and persecution. Paul writes to encourage them, strengthen their faith, and address questions about the return of Christ.");

    addSection("Important People",
            "Paul, Silvanus (also called Silas), and Timothy, who are associated with the letter; and the Christians in Thessalonica, whose faith and perseverance encouraged Paul.");

    addSection("Narrative of Events",
            "Chapter 1 commends the believers for their faith, love, and hope. Chapters 2–3 recall Paul's ministry among them, explain his concern for their spiritual growth, and describe Timothy's encouraging report. Chapters 4–5 give instructions about holy living, brotherly love, work, and the return of the Lord. Paul explains the hope of the resurrection and encourages believers to remain watchful, joyful, prayerful, and faithful.");

    addSection("Main Themes and Spiritual Lessons",
            "Faith, love, hope, perseverance, holiness, encouragement, the resurrection of believers, and the return of Jesus Christ.");

    addSection("What to Understand Before Reading",
            "The letter was written to encourage believers facing pressure because of their faith. Its teaching about the return of Christ is meant to strengthen hope and encourage faithful living, not produce fear or speculation.");
}

private void show2ThessaloniansIntroduction() {

    addSection("Historical Background and Setting",
            "Second Thessalonians is addressed to the same Christian community as the first letter. The believers continued to face persecution and confusion about the day of the Lord. Paul writes to correct misunderstandings, encourage perseverance, and address disorderly behaviour among some members.");

    addSection("Important People",
            "Paul, Silvanus, and Timothy, who are associated with the letter; and the believers in Thessalonica, who needed encouragement and clarification about the Lord's return.");

    addSection("Narrative of Events",
            "Chapter 1 encourages the believers to remain faithful under persecution and speaks of God's justice. Chapter 2 addresses confusion about the day of the Lord, explaining that certain events must occur before that day. Paul encourages the believers not to be easily shaken by misleading messages. Chapter 3 asks for prayer, addresses idleness and disorderly conduct, and encourages believers to continue doing what is right.");

    addSection("Main Themes and Spiritual Lessons",
            "Perseverance under persecution, sound teaching, the return of Christ, spiritual discernment, responsible work, and faithfulness.");

    addSection("What to Understand Before Reading",
            "This letter builds on the teaching of 1 Thessalonians. It corrects confusion about the day of the Lord and reminds believers not to abandon their responsibilities while waiting for Christ. Its message encourages patience, discernment, and steady faith.");
    }
    private void show1TimothyIntroduction() {

    addSection("Historical Background and Setting",
            "First Timothy is a pastoral letter written to Timothy, a young Christian leader serving in Ephesus. The church faced false teachings, disputes, and challenges involving leadership and conduct. The letter gives practical instructions for maintaining sound teaching and order within the church.");

    addSection("Important People",
            "Paul, the writer; Timothy, the recipient and church leader; Hymenaeus and Alexander, who are mentioned in connection with rejected faith and false teaching; and the men and women serving within the Christian community.");

    addSection("Narrative of Events",
            "Chapter 1 warns against false teaching and explains God's grace in Paul's own life. Chapters 2–3 give instructions concerning prayer, worship, and the qualifications of overseers and deacons. Chapter 4 warns against misleading teachings and encourages Timothy to remain faithful in his ministry. Chapters 5–6 explain how different groups within the church should be treated, address the responsibilities of leaders, and warn against the love of money.");

    addSection("Main Themes and Spiritual Lessons",
            "Sound doctrine, faithful leadership, prayer, godly character, church order, contentment, and responsible Christian service.");

    addSection("What to Understand Before Reading",
            "This letter focuses on the responsibilities of church leadership and the conduct expected within God's household. It teaches that spiritual leadership requires both sound teaching and a life that reflects the faith being taught.");
}

private void show2TimothyIntroduction() {

    addSection("Historical Background and Setting",
            "Second Timothy is a deeply personal letter from Paul to Timothy. Paul writes while facing imprisonment and the possibility of death. He encourages Timothy to remain faithful to Christ, preserve the Gospel, and continue serving despite opposition and difficult circumstances.");

    addSection("Important People",
            "Paul, the writer; Timothy, the recipient; Onesiphorus, who encouraged Paul; and individuals such as Demas, who is mentioned as having deserted Paul, and Luke, who remained with him.");

    addSection("Narrative of Events",
            "Chapter 1 encourages Timothy to remain courageous, guard the Gospel, and not be ashamed of Paul's suffering. Chapter 2 uses examples of soldiers, athletes, and farmers to explain faithful service and endurance. It also warns against foolish arguments and false teaching. Chapter 3 describes difficult times, warns about ungodly behaviour, and emphasises the importance of Scripture. Chapter 4 gives Paul's final charge to preach the Word, remain faithful, and complete his ministry. Paul also reflects on his approaching departure and mentions those who helped or abandoned him.");

    addSection("Main Themes and Spiritual Lessons",
            "Faithfulness, courage, perseverance, sound teaching, the authority of Scripture, endurance in hardship, and completing one's God-given responsibility.");

    addSection("What to Understand Before Reading",
            "The letter carries the seriousness of Paul's final encouragement to Timothy. It reminds readers that following Christ requires perseverance and that God's Word must remain central even when faithfulness becomes difficult.");
}

private void showTitusIntroduction() {

    addSection("Historical Background and Setting",
            "Titus is a pastoral letter written by Paul to Titus, who was serving among Christian communities on the island of Crete. These churches needed properly appointed leaders and instruction in sound doctrine and godly living. The letter addresses the relationship between Christian belief and everyday conduct.");

    addSection("Important People",
            "Paul, the writer; Titus, the recipient and church leader; and the believers in Crete, including those who needed correction because of false teaching and disorderly conduct.");

    addSection("Narrative of Events",
            "Chapter 1 instructs Titus to appoint qualified elders in every town and confront false teachers. Chapter 2 explains how older men and women, younger men and women, and servants should live in ways that reflect sound teaching. It also explains how God's grace teaches believers to reject ungodliness. Chapter 3 encourages submission to authorities, kindness, good works, and peaceful relationships while warning against foolish controversies and divisive people.");

    addSection("Main Themes and Spiritual Lessons",
            "Sound doctrine, godly leadership, grace, good works, self-control, kindness, and Christian responsibility.");

    addSection("What to Understand Before Reading",
            "Titus shows that genuine Christian teaching should produce visible changes in character and conduct. Good works do not earn salvation; rather, they are an important expression of the grace believers have received.");
}

private void showPhilemonIntroduction() {

    addSection("Historical Background and Setting",
            "Philemon is a personal letter written by Paul to Philemon, a Christian who had a church meeting in his home. The letter concerns Onesimus, who had become connected with Paul during his imprisonment. Paul appeals to Philemon to receive Onesimus with love and Christian fellowship.");

    addSection("Important People",
            "Paul, the writer; Philemon, the recipient; Onesimus, the person at the centre of the appeal; and Apphia, Archippus, and the church meeting in Philemon's house.");

    addSection("Narrative of Events",
            "The letter begins with Paul's greeting and thanksgiving for Philemon's faith and love. Paul then explains how Onesimus became important to him during his imprisonment. Rather than simply commanding Philemon, Paul appeals to him to receive Onesimus no longer merely as a servant but as a beloved brother in Christ. Paul also offers to take responsibility for any debt Onesimus may owe. The letter closes with confidence in Philemon's response, greetings, and Paul's hope of visiting.");

    addSection("Main Themes and Spiritual Lessons",
            "Forgiveness, reconciliation, Christian brotherhood, love, humility, responsibility, and the transformation of relationships through faith in Christ.");

    addSection("What to Understand Before Reading",
            "Philemon is one of the shortest books in the New Testament, but it carries an important message about how the Gospel should transform relationships. Read carefully to see how Paul appeals through love and encourages reconciliation rather than relying only on authority.");
}

private void showHebrewsIntroduction() {

    addSection("Historical Background and Setting",
            "Hebrews is addressed to Christians familiar with the Old Testament, its priesthood, sacrifices, covenant, and worship practices. The readers were experiencing pressure and discouragement, and the book encourages them to remain faithful to Christ. Its central message explains the superiority and sufficiency of Jesus over the earlier covenant arrangements.");

    addSection("Important People",
            "Jesus Christ, the central figure; Moses; Aaron; Melchizedek; the Old Testament people of faith, including Abel, Enoch, Noah, Abraham, Sarah, Moses, and others mentioned in chapter 11. The human author is not identified in the text, so this introduction does not assign a definite author.");

    addSection("Narrative of Events",
            "Chapters 1–2 establish the superiority of the Son over angels and explain His sharing in human life and suffering. Chapters 3–4 compare Jesus with Moses and discuss the promise of God's rest. Chapters 5–7 explain Jesus' priesthood, including the significance of Melchizedek. Chapters 8–10 describe the new covenant, Christ's sacrifice, and His once-for-all offering for sin. Chapters 11–12 present examples of faith and encourage believers to endure discipline and remain faithful. Chapter 13 gives practical instructions about love, hospitality, marriage, contentment, leadership, and worship.");

    addSection("Main Themes and Spiritual Lessons",
            "The supremacy of Christ, His priesthood, the new covenant, faith, perseverance, obedience, sacrifice, and confidence in God's promises.");

    addSection("What to Understand Before Reading",
            "Hebrews frequently refers to Old Testament people, worship practices, and sacrifices. Understanding these connections helps explain why the book presents Jesus as the perfect High Priest and His sacrifice as sufficient. Chapter 11 is especially important for understanding biblical faith.");
}
    private void showJamesIntroduction() {

    addSection("Historical Background and Setting",
            "James is addressed to believers described as belonging to the twelve tribes scattered among the nations. It speaks to Christian communities facing trials, divisions, poverty, favouritism, and challenges in living out their faith. The letter places strong emphasis on practical Christian conduct.");

    addSection("Important People",
            "James, who identifies himself as a servant of God and the Lord Jesus Christ; the scattered believers receiving the letter; and the rich and poor people whose treatment within the community is discussed.");

    addSection("Narrative of Events",
            "Chapter 1 encourages believers to remain steadfast through trials, seek wisdom from God, and become doers of the Word. Chapter 2 challenges favouritism and explains the relationship between faith and works. Chapter 3 discusses the power of the tongue, the importance of controlling speech, and the difference between earthly and godly wisdom. Chapter 4 warns against pride, selfish desires, and judging others. Chapter 5 addresses wealth, patience, prayer, suffering, and restoring those who wander from the truth.");

    addSection("Main Themes and Spiritual Lessons",
            "Faith expressed through actions, perseverance, wisdom, humility, controlled speech, prayer, fairness, and care for others.");

    addSection("What to Understand Before Reading",
            "James focuses on the practical evidence of genuine faith. Its teaching about faith and works should be understood alongside the message that salvation is God's gift. James emphasises that genuine faith produces a changed life and loving actions.");
}

private void show1PeterIntroduction() {

    addSection("Historical Background and Setting",
            "First Peter is addressed to believers scattered across several regions of Asia Minor. They were experiencing suffering, hostility, and social pressure because of their Christian faith. The letter encourages them to remain hopeful, live holy lives, and follow Christ's example even in difficult circumstances.");

    addSection("Important People",
            "Peter, identified in the opening of the letter as an apostle of Jesus Christ; the believers scattered across the named regions; Jesus Christ, whose suffering and resurrection form the foundation of the message; and Silvanus and Mark, who are mentioned near the end.");

    addSection("Narrative of Events",
            "Chapter 1 reminds believers of their living hope through Christ's resurrection and calls them to holiness. Chapter 2 describes believers as God's people and encourages them to live honourably, including under difficult authorities. Chapter 3 gives instructions about relationships, good conduct, and responding to suffering with gentleness. Chapter 4 encourages believers to live for God's will, use their gifts, and remain faithful when facing hardship. Chapter 5 gives instructions to church elders and younger believers, warns against pride, and encourages watchfulness and trust in God.");

    addSection("Main Themes and Spiritual Lessons",
            "Living hope, holiness, perseverance, humility, Christian identity, faithful conduct, and following Christ through suffering.");

    addSection("What to Understand Before Reading",
            "The letter was written to strengthen believers facing hardship. It does not promise a life without suffering; rather, it points to the hope found in Christ and teaches believers to respond to difficulties with faith, patience, and good conduct.");
}

private void show2PeterIntroduction() {

    addSection("Historical Background and Setting",
            "Second Peter addresses believers who needed to remain firm in their faith and guard against false teachers. It warns about destructive teachings, ungodly behaviour, and misunderstandings concerning the return of Christ. The letter encourages spiritual growth and confidence in God's promises.");

    addSection("Important People",
            "Jesus Christ, the central figure of the letter; the believers receiving its message; the apostles and prophets whose teaching is remembered; and false teachers whose conduct and teachings are strongly criticised. The letter does not provide a universally agreed identification of its human author.");

    addSection("Narrative of Events",
            "Chapter 1 encourages believers to grow in Christian character and reminds them of the reliability of the apostolic message and prophetic Scripture. Chapter 2 warns about false teachers, describing their destructive influence and the judgment awaiting ungodliness. Chapter 3 addresses those who question the promise of Christ's return, explains God's patience, and encourages believers to live holy and godly lives while awaiting the new heavens and new earth.");

    addSection("Main Themes and Spiritual Lessons",
            "Spiritual growth, sound teaching, discernment, God's judgment, the reliability of His promises, patience, and readiness for Christ's return.");

    addSection("What to Understand Before Reading",
            "Second Peter warns believers not to be misled by false teaching or discouraged when God's promises seem delayed. Its message about the Lord's return emphasises God's patience and calls believers to holiness and spiritual maturity.");
}

private void show1JohnIntroduction() {

    addSection("Historical Background and Setting",
            "First John addresses a Christian community facing confusion caused by people who had departed from the truth and were spreading misleading ideas about Jesus and Christian living. The letter strengthens believers by explaining how truth, obedience, love, and faith in Jesus identify genuine Christian fellowship.");

    addSection("Important People",
            "Jesus Christ, the Son of God and central figure of the letter; the believers receiving its message; and those described as false teachers or antichrists. The letter does not name its human author.");

    addSection("Narrative of Events",
            "Chapter 1 presents the message of life in Christ, the importance of walking in the light, and the need to confess sin. Chapter 2 explains obedience, love for fellow believers, and warnings against the world and false teaching. Chapter 3 describes the identity of God's children and the importance of practical love and righteousness. Chapter 4 teaches believers to test spiritual claims, explains that God is love, and calls them to love one another. Chapter 5 emphasises faith in Jesus Christ, the assurance of eternal life, and confidence in prayer.");

    addSection("Main Themes and Spiritual Lessons",
            "Love, truth, obedience, fellowship with God, forgiveness, discernment, faith in Jesus Christ, and assurance of eternal life.");

    addSection("What to Understand Before Reading",
            "The letter repeatedly connects genuine faith with right belief and right conduct. Its emphasis on love does not separate love from truth; believers are encouraged to love one another while remaining faithful to the true teaching about Jesus.");
}

private void show2JohnIntroduction() {

    addSection("Historical Background and Setting",
            "Second John is a short letter addressed to the chosen lady and her children, an expression that may refer to a Christian woman and her family or to a local church and its members. It addresses the need to remain faithful to the truth while showing love and practising discernment towards travelling teachers.");

    addSection("Important People",
            "The Elder, who identifies himself as the writer; the chosen lady and her children, who receive the message; and deceivers who deny the truth about Jesus Christ.");

    addSection("Narrative of Events",
            "The letter begins with greetings and expresses joy that some of the recipients are walking in the truth. It reminds them of the command to love one another and explains that genuine love involves obedience to God's commandments. The Elder then warns against deceivers who do not confess Jesus Christ as coming in the flesh. He instructs the recipients not to support or welcome such teachers in a way that would make them partners in their false work. The letter ends with the hope of a personal visit and a greeting from the children of the chosen sister.");

    addSection("Main Themes and Spiritual Lessons",
            "Truth, love, obedience, discernment, faithfulness to Christ, and responsibility in supporting Christian teaching.");

    addSection("What to Understand Before Reading",
            "Although very short, Second John balances Christian love with commitment to truth. It teaches that kindness should not become an excuse for supporting teachings that contradict the Gospel.");
}
    private void show3JohnIntroduction() {

    addSection("Historical Background and Setting",
            "Third John is a short personal letter addressed to Gaius, a Christian believer. It reflects the life of the early Church, where travelling teachers and Christian workers depended on the hospitality and support of fellow believers. The letter addresses faithfulness, hospitality, and problems involving leadership.");

    addSection("Important People",
            "The Elder, who identifies himself as the writer; Gaius, the recipient; Demetrius, who receives a good testimony; and Diotrephes, who is criticised for his pride and refusal to welcome other believers.");

    addSection("Narrative of Events",
            "The letter begins with the Elder expressing joy over Gaius' faithfulness and commitment to the truth. He commends Gaius for showing hospitality to travelling Christian workers and encourages him to continue supporting those who serve the Gospel. The Elder then criticises Diotrephes for seeking prominence, rejecting the Elder's authority, and refusing to welcome fellow believers. Demetrius is presented as someone with a good testimony. The letter ends with the hope of a personal visit and greetings.");

    addSection("Main Themes and Spiritual Lessons",
            "Faithfulness, hospitality, humility, Christian fellowship, truth, godly leadership, and supporting those who serve God.");

    addSection("What to Understand Before Reading",
            "Third John shows that even a small Christian community can face leadership challenges. It encourages believers to imitate what is good, remain faithful to the truth, and support genuine Christian service.");
}

private void showJudeIntroduction() {

    addSection("Historical Background and Setting",
            "Jude addresses believers who were facing the influence of ungodly teachers within their community. These individuals were distorting God's grace and encouraging immoral behaviour. The letter calls Christians to defend the faith and remain spiritually firm.");

    addSection("Important People",
            "Jude, who identifies himself as a servant of Jesus Christ and brother of James; Jesus Christ; the believers receiving the letter; and the ungodly teachers whose conduct and teaching are condemned. The letter also refers to biblical and traditional examples of judgment and rebellion.");

    addSection("Narrative of Events",
            "Jude begins by explaining that he intended to write about salvation but found it necessary to urge believers to contend for the faith. He warns about ungodly people who have entered the community and describes their behaviour through examples of rebellion and disobedience. He reminds readers of earlier judgments, including those involving Israel's unbelief, rebellious angels, and Sodom and Gomorrah. He then describes the character of false teachers and recalls warnings given by the apostles. The letter concludes by encouraging believers to build themselves up in faith, pray in the Holy Spirit, remain in God's love, show mercy, and trust God to keep them from falling.");

    addSection("Main Themes and Spiritual Lessons",
            "Defending the faith, discernment, obedience, God's judgment, perseverance, prayer, mercy, and confidence in God's keeping power.");

    addSection("What to Understand Before Reading",
            "Jude is a short but serious warning against false teaching and ungodly conduct. Its message is not simply to identify error but also to encourage believers to grow in faith, show mercy, and remain faithful to God.");
}

private void showRevelationIntroduction() {

    addSection("Historical Background and Setting",
            "Revelation is written to seven churches in the Roman province of Asia. These Christian communities were facing pressures such as persecution, compromise, false teaching, and spiritual complacency. The book uses visions, symbols, and prophetic language to reveal God's sovereignty, Christ's victory, the judgment of evil, and the final renewal of creation. Its human author identifies himself as John, writing from the island of Patmos.");

    addSection("Important People and Figures",
            "John, who receives and records the visions; Jesus Christ, presented as the victorious Lamb and King; the seven churches and their angels or messengers; the twenty-four elders; the four living creatures; the dragon; the beast; the false prophet; Babylon; and the people who remain faithful to God.");

    addSection("Narrative of Events",
            "Chapters 1–3 introduce the risen Christ and His messages to the seven churches, calling them to repentance, faithfulness, and perseverance. Chapters 4–5 describe God's heavenly throne and the Lamb who is worthy to open the scroll. Chapters 6–11 present the opening of the seals, the sounding of the trumpets, and events involving judgment and God's witnesses. Chapters 12–14 describe the conflict involving the dragon, the beasts, and the people who remain faithful to God. Chapters 15–16 present the seven bowls of God's judgment. Chapters 17–18 describe the judgment of Babylon, while chapter 19 celebrates God's victory and the coming of Christ as the victorious King. Chapter 20 describes the final judgment. Chapters 21–22 reveal the new heaven and new earth, the New Jerusalem, the river and tree of life, and God's promise to make all things new.");

    addSection("Main Themes and Spiritual Lessons",
            "God's sovereignty, the victory of Jesus Christ, faithfulness under pressure, judgment of evil, perseverance, worship, hope, and the promise of a renewed creation.");

    addSection("What to Understand Before Reading",
            "Revelation is rich in symbols, visions, and Old Testament references. Not every image should be interpreted as a straightforward description of an ordinary event. Different Christian traditions understand some prophetic details differently. Read carefully, paying attention to the repeated call to remain faithful to Christ and the book's central assurance that God will ultimately defeat evil and dwell with His people.");
}
    
}

       
