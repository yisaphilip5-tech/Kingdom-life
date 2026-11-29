
package com.kingdomlife.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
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
        page.setPadding(18, 10, 18, 30);
        page.setBackgroundColor(Color.WHITE);

        scrollView.addView(page);
        setContentView(scrollView);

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
    
}

       
