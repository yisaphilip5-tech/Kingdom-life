
package com.kingdomlife.app;

import android.app.AlertDialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

public class BibleWordSearch {

    private final MainActivity activity;
    private final LinearLayout content;
    private final SharedPreferences prefs;

    private final int purple = Color.rgb(30, 24, 55);
    private final int gold = Color.rgb(184, 134, 11);
    private final int white = Color.WHITE;

    
private int level = 1;
private int score = 0;

// Bible Word Search categories
private static final int CATEGORY_BEGINNINGS = 0;
private static final int CATEGORY_ADVANCEMENT = 1;
private static final int CATEGORY_OVERCOMERS = 2;

private int currentCategory = CATEGORY_BEGINNINGS;
private int categoryLevel = 1;

// Advancement: limited moves
private int remainingMoves = 0;

// Overcomers: timed gameplay
private int remainingSeconds = 60;
private android.os.CountDownTimer wordSearchTimer;
    
    private char[][] grid;
    private int gridSize;

    private String[] words;
    private final Set<String> foundWords = new HashSet<>();
    private final Set<String> highlightedCells = new HashSet<>();

    private TextView statusText;
    private TextView wordsText;
    private WordGridView gridView;

    private int startRow = -1;
    private int startCol = -1;
    private int endRow = -1;
    private int endCol = -1;

    private android.media.MediaPlayer wordSearchTick;
    
private final String[][] levelWords = {

        // LEVELS 1–10: ORIGINAL COLLECTIONS
        {"JESUS", "FAITH", "GRACE", "PRAYER"},
        {"MOSES", "DAVID", "NOAH", "ABRAHAM", "ISAAC"},
        {"GOSPEL", "CHURCH", "SPIRIT", "BIBLE", "TRUTH"},
        {"HEAVEN", "ANGEL", "MERCY", "PEACE", "LOVE"},
        {"PRAISE", "WORSHIP", "GLORY", "HOLY", "LORD"},
        {"PROPHET", "DISCIPLE", "APOSTLE", "KING", "SHEPHERD"},
        {"SALVATION", "FORGIVEN", "ETERNAL", "COVENANT"},
        {"BETHLEHEM", "JERUSALEM", "GALILEE", "JORDAN"},
        {"RIGHTEOUS", "OBEDIENCE", "WISDOM", "PATIENCE"},
        {"RESURRECTION", "COMMANDMENT", "REDEMPTION"},

        // LEVELS 11–20: THE EARLY WORLD
        {"ADAM", "EVE", "EDEN", "SERPENT"},
        {"CAIN", "ABEL", "OFFERING", "ALTAR"},
        {"ENOCH", "METHUSELAH", "LAMECH", "GENEALOGY"},
        {"FLOOD", "RAINBOW", "DOVE", "OLIVE"},
        {"BABEL", "TOWER", "LANGUAGE", "NATIONS"},
        {"HARAN", "CANAAN", "LOT", "SARAH"},
        {"REBEKAH", "WELL", "CAMELS", "SERVANT"},
        {"JACOB", "ESAU", "LENTIL", "BIRTHRIGHT"},
        {"JOSEPH", "DREAMS", "SHEAVES", "COLOURS"},
        {"EGYPT", "FAMINE", "GOSHEN", "PHARAOH"},

        // LEVELS 21–30: THE PATRIARCHS AND JOSEPH
        {"POTIPHAR", "PRISON", "CUPBEARER", "BAKER"},
        {"BENJAMIN", "JUDAH", "REUNION", "BROTHERS"},
        {"MANASSEH", "EPHRAIM", "BLESSING", "RIGHTHAND"},
        {"MACHPELAH", "HEBRON", "BURIAL", "TOMB"},
        {"MORIAH", "RAM", "SACRIFICE", "PROMISE"},
        {"HAGAR", "ISHMAEL", "SHUR", "SPRING"},
        {"MELCHIZEDEK", "SALEM", "TITHE", "PRIEST"},
        {"PENUEL", "LADDER", "BETHEL", "PILLAR"},
        {"DINAH", "SIMEON", "LEVI", "REUBEN"},
        {"ZEBULUN", "ISSACHAR", "NAPHTALI", "GAD"},

        // LEVELS 31–40: MOSES AND THE EXODUS
        {"AARON", "MIRIAM", "JOCHEBED", "AMRAM"},
        {"BULRUSHES", "BASKET", "MIDIAN", "HOREB"},
        {"BURNING", "BUSH", "STAFF", "SANDALS"},
        {"LOCUSTS", "HAIL", "DARKNESS", "BOILS"},
        {"PASSOVER", "LAMB", "LINTEL", "UNLEAVENED"},
        {"REDSEA", "CHARIOTS", "WIND", "CLOUD"},
        {"MANNA", "QUAIL", "MARAH", "ELIM"},
        {"SINAI", "TABLETS", "THUNDER", "TRUMPET"},
        {"TABERNACLE", "CURTAIN", "VEIL", "ARK"},
        {"BEZALEL", "AHOLIAB", "BRONZE", "INCENSE"},

        // LEVELS 41–50: ISRAEL IN THE WILDERNESS
        {"JOSHUA", "CALEB", "CANAANITE", "SPIES"},
        {"JERICHO", "RAHAB", "SCARLET", "WALLS"},
        {"JORDANRIVER", "MEMORIAL", "STONES", "GILGAL"},
        {"ACHAN", "AI", "SPOILS", "ACHOR"},
        {"DEBORAH", "BARAK", "JAEL", "SISERA"},
        {"GIDEON", "MIDIANITES", "FLEECE", "TORCHES"},
        {"SAMSON", "DELILAH", "NAZARITE", "PHILISTINES"},
        {"RUTH", "NAOMI", "BOAZ", "HARVEST"},
        {"ORPAH", "OBED", "KINSMAN", "GLEANING"},
        {"SAMUEL", "HANNAH", "ELKANAH", "SHILOH"},

        // LEVELS 51–60: KINGS AND PROPHETS
        {"SAUL", "JONATHAN", "ARMOUR", "GILBOA"},
        {"GOLIATH", "SLING", "STONE", "ELAH"},
        {"NATHAN", "BATHSHEBA", "URIAH", "THRONE"},
        {"SOLOMON", "TEMPLE", "CEDAR", "DEDICATION"},
        {"REHOBOAM", "JEROBOAM", "JUDAH", "ISRAEL"},
        {"ELIJAH", "CARMEL", "BAAL", "FIRE"},
        {"ELISHA", "NAAMAN", "LEPROSY", "GEHAZI"},
        {"HEZEKIAH", "ISAIAH", "SENNACHERIB", "ASSYRIA"},
        {"JOSIAH", "HULDAH", "SCROLL", "REFORM"},
        {"JEREMIAH", "BARUCH", "BABYLON", "EXILE"},

        // LEVELS 61–70: THE RETURN AND THE WISDOM BOOKS
        {"EZRA", "NEHEMIAH", "PERSIA", "DECREE"},
        {"ZERUBBABEL", "JESHUA", "FOUNDATION", "ALTARS"},
        {"ESTHER", "MORDECAI", "HAMAN", "SHUSHAN"},
        {"JOB", "UZ", "ELIPHAZ", "BILDAD"},
        {"ZOPHAR", "ELIHU", "ASHES", "INTEGRITY"},
        {"PSALM", "HARP", "LYRE", "PIPES"},
        {"PROVERBS", "FOOL", "PRUDENCE", "DILIGENCE"},
        {"ECCLESIASTES", "VANITY", "SEASONS", "LABOUR"},
        {"SONG", "SHULAMITE", "BELOVED", "VINEYARD"},
        {"DANIEL", "NEBUCHADNEZZAR", "BABYLONIAN", "IMAGE"},

        // LEVELS 71–80: THE LIFE OF JESUS
        {"MARY", "SWADDLING", "NAZARETH", "MANGER"},
        {"SIMEON", "ANNA", "BLESSING", "INFANT"},
        {"JOHN", "BAPTIST", "REPENT", "HONEY"},
        {"TEMPTATION", "SATAN", "DESERT", "SCRIPTURE"},
        {"CANA", "WEDDING", "WATERPOTS", "WINE"},
        {"NICODEMUS", "PHARISEE", "TEACHER", "NIGHT"},
        {"ZACCHAEUS", "SYCOMORE", "TAX", "PUBLICAN"},
        {"BARTIMAEUS", "BLIND", "CRIED", "HIGHWAY"},
        {"LAZARUS", "MARTHA", "WEEPING", "BETHANY"},
        {"GOLGOTHA", "CROSS", "NAILS", "VINEGAR"},

        // LEVELS 81–90: THE TEACHINGS AND MIRACLES OF JESUS
        {"PARABLE", "SOWER", "SEED", "SOIL"},
        {"TALENTS", "MINAS", "SERVANTS", "ACCOUNT"},
        {"SAMARITAN", "INN", "NEIGHBOUR", "COMPASSION"},
        {"PRODIGAL", "FATHER", "INHERITANCE", "RETURN"},
        {"LEAVEN", "MUSTARD", "PEARL", "TREASURE"},
        {"FISHES", "LOAVES", "MULTITUDE", "BASKETS"},
        {"STORM", "BOAT", "WAVES", "CALM"},
        {"JAIRUS", "DAUGHTER", "GARMENT", "HEALING"},
        {"TRANSFIGURATION", "PETER", "JAMES", "MOUNTAIN"},
        {"GARDEN", "GETHSEMANE", "CUP", "BETRAYAL"},

        // LEVELS 91–100: THE EARLY CHURCH
        {"PENTECOST", "TONGUES", "FLAME", "UPPERROOM"},
        {"STEPHEN", "MARTYR", "SANHEDRIN", "WITNESS"},
        {"PHILIP", "ETHIOPIAN", "EUNUCH", "CHARIOT"},
        {"SIGHT", "TARSUS", "ANANIAS", "DAMASCUS"},
        {"CORNELIUS", "CENTURION", "ALMS", "VISION"},
        {"BARNABAS", "MARK", "CYPRUS", "MISSION"},
        {"LYDIA", "THYATIRA", "PURPLE", "PHILIPPI"},
       {"SILAS", "TIMOTHY", "EARTHQUAKE", "HYMNS"},
        {"AQUILA", "PRISCILLA", "APOLLOS", "CORINTH"},
        {"PATMOS", "REVELATION", "LAMPSTAND", "BOOK"}
};
    // ADVANCEMENT: LEVELS 101–200
private final String[][] advancementWords = {
    {"OTHNIEL", "EHUD", "SHAMGAR", "EGLON"},
    {"TOLA", "JAIR", "IBZAN", "ELON"},
    {"ABDON", "JEPHTHAH", "GILEAD", "MIZPAH"},
    {"BOCHIM", "OPHRAH", "ABIEZER", "ZEBE"},
    {"PENIEL", "JABESH", "GILEADITES", "AMMON"},
    {"JABIN", "HAZOR", "KISHON", "MEGIDDO"},
    {"HAROSHETH", "CHARIOTRY", "NAPHTALI", "ZEBULUN"},
    {"ABIMELECH", "SHECHEM", "THEBEZ", "MILLSTONE"},
    {"JOTHAM", "BRAMBLE", "CEDAR", "OLIVE"},
    {"ELON", "PIRATHON", "AMALek", "EPHRAIM"},
    {"IBZAN", "BETHLEHEMITE", "DAUGHTERS", "SONS"},
    {"GILEAD", "TOB", "AMMONITES", "VOW"},
    {"SHIBBOLETH", "EPHRAIMITE", "FORD", "JORDAN"},
    {"SUKKOTH", "PENUEL", "ZEBah", "ZALMUNNA"},
    {"TIRZAH", "OPHRAH", "ABIEZER", "MANASSEH"},
    {"JERUBBAAL", "BAALBERITH", "SHECHEM", "MILLSTONE"},
    {"JABIN", "SISERA", "HEBER", "KENITE"},
    {"KEDESH", "BARAK", "DEBORAH", "TABOR"},
    {"JAEL", "HAMMER", "TENTPEG", "MILK"},
    {"MEROZ", "KISHON", "TARBOUR", "JORDAN"},
    {"ELKANAH", "PENINNAH", "HANNAH", "SHILOH"},
    {"HOPHNI", "PHINEHAS", "ELI", "ICABOD"},
    {"EBENEZER", "APHEK", "ASHDOD", "DAGON"},
    {"RAMATHAIM", "ZUPH", "Ramah", "NAZIR"},
    {"KIRJATH", "JEARIM", "ABINADAB", "UZZAH"},
    {"NOB", "AHIMELECH", "DOEG", "EPISTLE"},
    {"KEILAH", "ZIPH", "MAON", "ENGEDI"},
    {"ADULLAM", "HARETH", "HORESH", "CARMEL"},
    {"ZIKLAG", "ACHISH", "GATH", "PHILISTIA"},
    {"ENROGEL", "GIHON", "SILOAM", "OPHEL"},
    {"HARAM", "HIEL", "JERICHO", "BETHEL"},
    {"TIRZAH", "OMRI", "SAMARIA", "DAN"},
    {"AHAB", "JEZEBEL", "NABOTH", "JEZREEL"},
    {"MICAIAH", "RAMOTH", "GILEAD", "AHAB"},
    {"JEHU", "JEHORAM", "AHaziah", "Jezebel"},
    {"ATHALIAH", "JOASH", "JEHOIADA", "TEMPLE"},
    {"AMAZIAH", "UZZIAH", "AZARIAH", "JOTHAM"},
    {"AHaz", "PEKAH", "REZIN", "DAMASCUS"},
    {"MANASSEH", "AMON", "JOSIAH", "HULDAH"},
    {"JEHOIAKIM", "JEHOIACHIN", "ZEDEKIAH", "RIBLAH"},
    {"GEDALIAH", "MIZPAH", "ISHMAEL", "BAALIS"},
    {"SHESHBAZZAR", "ZERUBBABEL", "JESHUA", "DARIUS"},
    {"TATTAI", "SHEThar", "BOZNAI", "DECREE"},
    {"HAGGAI", "ZECHARIAH", "FOUNDATION", "GOVERNOR"},
    {"MALACHI", "TITHES", "STOREHOUSE", "MESSENGER"},
    {"TOBIAS", "SANBALLAT", "GESHEM", "ASHDOD"},
    {"HANANI", "HANANIAH", "NEHEMIAH", "CITADEL"},
    {"MORDECAI", "ESTHER", "VASHTI", "AHASUERUS"},
    {"HADASSAH", "SHUSHAN", "PURIM", "SCEPTER"},
    {"HAMAN", "ZERESH", "HARBONAH", "BIGTHAN"},
    {"BILDA D", "ZOPHAR", "ELIPHAZ", "TEMANITE"},
    {"BEHEMOTH", "LEVIATHAN", "WHIRLWIND", "UZ"},
    {"JEDUTHUN", "ASAPH", "HEMAN", "ETHAN"},
    {"SELah", "MASKIL", "Michtam", "SHIGGAION"},
    {"ALAMOTH", "SHEMINITH", "GITTITH", "NEGINOTH"},
    {"JAH", "HALLELUJAH", "HOSANNA", "AMEN"},
    {"SHEKINAH", "ORACLE", "MERCYSEAT", "CHERUBIM"},
    {"URIM", "THUMMIM", "EPHOD", "BREASTPLATE"},
    {"SABBATH", "JUBILEE", "SHEMITTAH", "REDEMPTION"},
    {"GERIZIM", "EBAL", "SHECHEM", "SAMARIA"},
    {"GADARA", "GERASA", "DECAPOLIS", "PEREA"},
    {"BETHSAIDA", "CHORAZIN", "CAPERNAUM", "MAGDALA"},
    {"EMMAUS", "ARIMATHEA", "NICODEMUS", "JOSEPH"},
    {"BARABBAS", "PILATE", "HEROD", "CAESAR"},
    {"MALCHUS", "KEDRON", "GABBATHA", "PRAETORIUM"},
    {"BETHESDA", "SILOAM", "POOL", "PORCH"},
    {"GABRIEL", "MICHAEL", "CHERUB", "SERAPH"},
    {"ELIZABETH", "ZECHARIAH", "JOHN", "FORERUNNER"},
    {"JOANNA", "SUSANNA", "SALOME", "MAGDALENE"},
    {"CLEOPAS", "JOSEPH", "ARIMATHEA", "TOMB"},
    {"MATTHIAS", "BARSABBAS", "JUDAS", "ISCARIOT"},
    {"GAMALIEL", "TARSUS", "PHARISEE", "LAW"},
    {"TABITHA", "DORCAS", "JOPPA", "TANNER"},
    {"AGABUS", "CLAUDIUS", "FAMINE", "ANTIOCH"},
    {"SERGIUS", "PAULUS", "ELYMAS", "PAPHOS"},
    {"LYSTRA", "DERBE", "ICONIUM", "PISIDIA"},
    {"EPHESUS", "ARTEMIS", "DEMETRIUS", "SILVERSMITH"},
    {"TROAS", "ASSOS", "MITYLENE", "MILETUS"},
    {"TYCHICUS", "TROPHIMUS", "ARISTARCHUS", "SECUNDUS"},
    {"EPAPHRODITUS", "EUODIA", "SYNTYCHE", "CLEMENT"},
    {"ONESIMUS", "PHILEMON", "ARCHIPPUS", "EPAPHRAS"},
    {"TITUS", "CRETE", "NICOPOLIS", "Zenas"},
    {"TIMOTHY", "LOIS", "EUNICE", "EPHESUS"},
    {"TROAS", "CARPUS", "CLOAK", "PARCHMENTS"},
    {"MARCUS", "LUCAS", "DEMAS", "CRESCENS"},
    {"PHYGELLUS", "HERMOGENES", "ONESIPHORUS", "ERASTUS"},
    {"PHOEBE", "CENCHREA", "GREETINGS", "PATRON"},
    {"JUNIA", "ANDRONICUS", "URBANUS", "STACHYS"},
    {"ERASTUS", "QUARTUS", "TERTIUS", "Gaius"},
    {"SOSTHENES", "CRISPUS", "FORTUNATUS", "ACHAICUS"},
    {"STEPHANAS", "CHLOE", "CEPHAS", "APOLLOS"},
    {"EPENETUS", "MARY", "AMPLIAS", "ANDRONICUS"},
    {"PERSIS", "TRYPHENA", "TRYPHOSA", "RUFUS"},
    {"HERODION", "NARCISSUS", "ASYNCRITUS", "PHLEGON"},
    {"HERMAS", "PATROBAS", "PHILOLOGUS", "JULIA"},
    {"OLYMPAS", "TERTULLUS", "FELIX", "FESTUS"},
    {"AGRIPPA", "BERNICE", "PORCIUS", "CAESAREA"},
    {"PHILIPPIANS", "COLOSSIANS", "GALATIANS", "THESSALONIANS"},
    {"CORINTHIANS", "ROMANS", "HEBREWS", "EPHESIANS"},
    {"JAMES", "JUDE", "PETER", "JOHN"},
    {"THESSALONICA", "BEREA", "ATHENS", "MARS HILL"},
    {"AREOPAGUS", "CORINTH", "CENCHREA", "ACHAIA"},
    {"MALTA", "SYRACUSE", "POTIOLI", "APPII"},
    {"PHENICE", "CYPRUS", "SIDON", "MYRA"},
    {"ADRAMYTTIUM", "FAIRHAVENS", "LASEA", "EUROCLYDON"},
    {"MELITA", "PUBLIUS", "VIPER", "ROME"},
    {"EPHESUS", "SMYRNA", "PERGAMOS", "THYATIRA"},
    {"SARDIS", "PHILADELPHIA", "LAODICEA", "LAMP"}
};

// OVERCOMERS: LEVELS 201–300
private final String[][] overcomersWords = {
    {"CONQUER", "ENDURE", "TRIUMPH", "VICTORY"},
    {"OVERCOME", "STEADFAST", "PERSEVERE", "FAITHFUL"},
    {"BOLDNESS", "COURAGE", "STRENGTH", "MIGHT"},
    {"DELIVERER", "REFUGE", "FORTRESS", "SHIELD"},
    {"ARMOUR", "HELMET", "BREASTPLATE", "SWORD"},
    {"SHIELD", "BUCKLER", "BATTLE", "WARRIOR"},
    {"GIRDLE", "GREAVES", "SPEAR", "JAVELIN"},
    {"GREATNESS", "HONOUR", "DIGNITY", "MAJESTY"},
    {"EXALT", "UPLIFT", "PRESERVE", "ESTABLISH"},
    {"FAITHFULNESS", "GOODNESS", "KINDNESS", "PATIENCE"},
    {"LONGSUFFERING", "GENTLENESS", "TEMPERANCE", "MEEKNESS"},
    {"FORBEARANCE", "BROTHERLY", "CHARITY", "GOODWILL"},
    {"ABOUND", "INCREASE", "MULTIPLY", "PROSPER"},
    {"FRUITFUL", "FLOURISH", "THRIVE", "REPLENISH"},
    {"ABUNDANCE", "FULLNESS", "OVERFLOW", "RICHES"},
    {"TREASURE", "INHERIT", "HEIR", "KINGDOM"},
    {"CROWN", "THRONE", "SCEPTRE", "REIGN"},
    {"DOMINION", "AUTHORITY", "POWER", "GLORY"},
    {"ANOINTING", "ANOINTED", "OIL", "HORN"},
    {"WITNESS", "TESTIMONY", "CONFESSION", "DECLARE"},
    {"PREVAIL", "PERSEVERE", "STAND", "RESIST"},
    {"SUBMIT", "HUMBLE", "OBEY", "FOLLOW"},
    {"WATCHFUL", "SOBER", "ALERT", "VIGILANT"},
    {"PRUDENT", "DISCERN", "UNDERSTAND", "COUNSEL"},
    {"INSTRUCTION", "KNOWLEDGE", "INSIGHT", "LEARNING"},
    {"REPROOF", "CORRECTION", "CHASTEN", "DISCIPLINE"},
    {"MEDITATE", "REMEMBER", "CONSIDER", "PONDER"},
    {"CONFIDENCE", "ASSURANCE", "HOPE", "TRUST"},
    {"WAIT", "REST", "RENEW", "STRENGTHEN"},
    {"REFRESH", "RESTORE", "REVIVE", "REPAIR"},
    {"COMFORT", "CONSOLE", "ENCOURAGE", "UPHOLD"},
    {"HELPER", "ADVOCATE", "INTERCESSOR", "MEDIATOR"},
    {"INTERCEDE", "SUPPLICATION", "PETITION", "REQUEST"},
    {"THANKSGIVING", "GRATITUDE", "BLESSING", "PRAISE"},
    {"REJOICE", "GLADNESS", "JOYFUL", "MIRTH"},
    {"SINGING", "MELODY", "HARMONY", "PSALMODY"},
    {"SANCTIFY", "HOLINESS", "PURE", "CLEANSE"},
    {"JUSTIFY", "JUSTICE", "UPRIGHT", "BLAMELESS"},
    {"RECONCILE", "ATONEMENT", "PROPITIATION", "PARDON"},
    {"ADOPTION", "SONSHIP", "CHILDREN", "FATHER"},
    {"BORNAGAIN", "REGENERATE", "NEWNESS", "RENEWAL"},
    {"TRANSFORM", "CONFORM", "RENEWING", "MIND"},
    {"RESIST", "FLEE", "SUBMIT", "DRAWNEAR"},
    {"TEMPTATION", "ESCAPE", "TRIAL", "TRIBULATION"},
    {"PERSECUTION", "AFFLICTION", "SUFFERING", "PATIENCE"},
    {"TRUSTWORTHY", "UNSHAKEN", "IMMOVABLE", "ABIDING"},
    {"FOUNDATION", "CORNERSTONE", "ANCHOR", "ROCK"},
    {"SHELTER", "HIDINGPLACE", "STRONGHOLD", "SANCTUARY"},
    {"LIFEGIVER", "SAVIOUR", "REDEEMER", "LORD"},
    {"EMMANUEL", "MESSIAH", "CHRIST", "KING"},
    {"LAMB", "SHEPHERD", "VINE", "DOOR"},
    {"LIGHT", "LAMP", "WAY", "TRUTH"},
    {"WATER", "LIVINGWATER", "BREAD", "MANNA"},
    {"RESURRECT", "RAISE", "ASCEND", "GLORIFY"},
    {"ETERNITY", "EVERLASTING", "IMMORTAL", "INCORRUPTIBLE"},
    {"NEWHEAVEN", "NEWEARTH", "ZION", "PARADISE"},
    {"JERUSALEM", "FOUNDATION", "GATES", "STREETS"},
    {"RIVER", "CRYSTAL", "TREE", "LEAVES"},
    {"LIFECROWN", "VICTORSCROWN", "REWARD", "INHERITANCE"},
    {"BOOKLIFE", "SEAL", "SCROLL", "THRONE"},
    {"ALPHA", "OMEGA", "BEGINNING", "END"},
    {"FAITHFUL", "TRUE", "WITNESS", "FIRSTBORN"},
    {"LION", "JUDAH", "ROOT", "DAVID"},
    {"OVERCOMER", "CONQUEROR", "VICTOR", "WINNER"},
    {"REWARD", "CROWNED", "REIGNING", "GLORIOUS"},
    {"BLESSED", "HOLY", "RIGHTEOUS", "JUST"},
    {"PEACEABLE", "GENTLE", "MERCIFUL", "PURE"},
    {"MERCY", "COMPASSION", "PITY", "KINDNESS"},
    {"GENEROSITY", "GIVING", "LIBERAL", "CHEERFUL"},
    {"HOSPITALITY", "SERVANT", "MINISTER", "STEWARD"},
    {"LABOUR", "DILIGENCE", "INDUSTRY", "FAITHFUL"},
    {"HARVEST", "REAP", "SOW", "SEEDTIME"},
    {"PLOUGH", "SOWING", "WATERING", "INCREASE"},
    {"RUNNER", "RACE", "COURSE", "FINISH"},
    {"CROWNED", "PRIZE", "REWARD", "STRIVING"},
    {"TEMPLE", "ALTAR", "SACRIFICE", "OFFERING"},
    {"FRAGRANCE", "INCENSE", "SWEETSMELL", "ACCEPTABLE"},
    {"VESSEL", "POTTER", "CLAY", "HONOUR"},
    {"SANCTUARY", "HOLYPLACE", "TABERNACLE", "DWELLING"},
    {"PILGRIM", "STRANGER", "SOJOURNER", "HEAVENLY"},
    {"JOURNEY", "PATHWAY", "HIGHWAY", "FOOTSTEPS"},
    {"GATEWAY", "NARROW", "STRAIT", "ENTRANCE"},
    {"WATCHMAN", "SENTINEL", "TRUMPETER", "WARNING"},
    {"SOLDIER", "CAPTAIN", "COMMANDER", "HOST"},
    {"BATTLE", "VICTORY", "CONFLICT", "CONQUER"},
    {"PILLAR", "SUPPORT", "STABILITY", "UPHOLD"},
    {"ROOTED", "GROUNDED", "BUILTUP", "ESTABLISHED"},
    {"ABIDE", "DWELL", "REMAIN", "CONTINUE"},
    {"FRUIT", "BRANCH", "VINEYARD", "PRUNING"},
    {"SEALING", "PROMISE", "COVENANT", "ASSURANCE"},
    {"INHERIT", "PORTION", "LOT", "POSSESSION"},
    {"DELIVERANCE", "SALVATION", "RESCUE", "LIBERTY"},
    {"FREEDOM", "RELEASE", "REDEMPTION", "JUBILEE"},
    {"RESTORATION", "RECOVERY", "HEALING", "WHOLENESS"},
    {"PERFECT", "MATURE", "COMPLETE", "FINISHED"},
    {"ENDURETH", "OVERCOMETH", "KEEPETH", "FAINTETH"},
    {"WATCH", "PRAY", "STAND", "BELIEVE"},
    {"HOPE", "FAITH", "LOVE", "CHARITY"},
    {"GLORIFY", "MAGNIFY", "EXALT", "WORSHIP"},
    {"ALLELUIA", "HOSANNA", "AMEN", "MARANATHA"},
    {"COME", "LORD", "JESUS", "QUICKLY"}
};
    private String[][] getWordsForCategory() {
    switch (currentCategory) {
        case CATEGORY_ADVANCEMENT:
            return advancementWords;

        case CATEGORY_OVERCOMERS:
            return overcomersWords;

        default:
            return levelWords;
    }
    }
    private String getCategoryProgressKey() {
    switch (currentCategory) {
        case CATEGORY_ADVANCEMENT:
            return "advancement_highest_level";

        case CATEGORY_OVERCOMERS:
            return "overcomers_highest_level";

        default:
            return "beginnings_highest_level";
    }
}

private String getCategoryName() {
    switch (currentCategory) {
        case CATEGORY_ADVANCEMENT:
            return "Advancement";

        case CATEGORY_OVERCOMERS:
            return "Overcomers";

        default:
            return "Beginnings";
    }
}
    private int getMoveLimit(int categoryLevel) {
    if (categoryLevel <= 4) return 20;
    if (categoryLevel <= 9) return 17;
    if (categoryLevel <= 15) return 19;
    if (categoryLevel <= 21) return 15;
    if (categoryLevel <= 26) return 13;
    if (categoryLevel <= 33) return 16;
    if (categoryLevel <= 39) return 12;
    if (categoryLevel <= 45) return 10;
    if (categoryLevel <= 51) return 8;
    if (categoryLevel <= 57) return 11;
    if (categoryLevel <= 64) return 14;
    if (categoryLevel <= 70) return 9;
    if (categoryLevel <= 76) return 12;
    if (categoryLevel <= 83) return 16;
    if (categoryLevel <= 89) return 13;
    if (categoryLevel <= 95) return 18;

    return 15;
    }
    private int getStartingSeconds(int categoryLevel) {
    int[] timeLimits = {
        60, 55, 50, 45, 40, 35, 30
    };

    return timeLimits[(categoryLevel - 1) % timeLimits.length];
    }
    private void stopWordSearchTimer() {
    if (wordSearchTimer != null) {
        wordSearchTimer.cancel();
        wordSearchTimer = null;
        stopWordSearchTick();
    }
    }
    
private void startWordSearchTimer() {

    stopWordSearchTimer();

    wordSearchTimer = new android.os.CountDownTimer(
            remainingSeconds * 1000L,
            1000L
    ) {
        @Override
        public void onTick(long millisUntilFinished) {

            remainingSeconds = (int) Math.ceil(
                    millisUntilFinished / 1000.0
            );

            if (statusText != null) {
                statusText.setText(
                        "Found: " + foundWords.size() +
                        " / " + words.length +
                        "\nTime remaining: " +
                        remainingSeconds + "s"
                );
            }
        }

        @Override
        public void onFinish() {
            remainingSeconds = 0;
            showTimeUpScreen();
        }
    }.start();

startWordSearchTick();
}
    private void startWordSearchTick() {

    stopWordSearchTick();

    try {
        wordSearchTick =
                android.media.MediaPlayer.create(
                        activity,
                        R.raw.bible_challenge_tick
                );

        if (wordSearchTick != null) {
            wordSearchTick.setLooping(true);
            wordSearchTick.start();
        }

    } catch (Exception e) {
        android.util.Log.e(
                "WordSearch",
                "Could not start ticking sound",
                e
        );
    }
}

private void stopWordSearchTick() {

    if (wordSearchTick != null) {
        try {
            if (wordSearchTick.isPlaying()) {
                wordSearchTick.stop();
            }
        } catch (IllegalStateException e) {
            android.util.Log.e(
                    "WordSearch",
                    "Error stopping ticking sound",
                    e
            );
        } finally {
            wordSearchTick.release();
            wordSearchTick = null;
        }
    }
}
    
    private String getWordRewardKey(String word) {
    return "category_" + currentCategory
            + "_level_" + categoryLevel
            + "_word_" + word;
    }
    
    private final int[][] directions = {
            {0, 1}, {0, -1},
            {1, 0}, {-1, 0},
            {1, 1}, {-1, -1},
            {1, -1}, {-1, 1}
    };

    public BibleWordSearch(MainActivity activity) {
        this.activity = activity;
        this.content = activity.content;

        prefs = activity.getSharedPreferences(
                "KingdomLifeWordSearchPrefs",
                Context.MODE_PRIVATE
        );

        level = prefs.getInt("highest_level", 1);
        score = prefs.getInt("total_score", 0);
        // Transfer old Word Search points into Kingdom Life once.
if (!prefs.getBoolean("legacy_score_migrated", false)) {

    activity.totalPoints += score;

    activity.prefs.edit()
            .putInt("totalPoints", activity.totalPoints)
            .apply();

    // Protect previously earned words from being rewarded again.
    int previousHighestLevel =
            prefs.getInt("highest_level", 1);

    if (score > 0) {

        for (int oldLevel = 1;
             oldLevel <= previousHighestLevel;
             oldLevel++) {

            String[] oldWords =
                    levelWords[(oldLevel - 1) % levelWords.length];

            for (String oldWord : oldWords) {
                prefs.edit()
                        .putBoolean(
                                "level_" + oldLevel + "_word_" + oldWord,
                                true
                        )
                        .apply();
            }
        }
    }

    prefs.edit()
            .putBoolean("legacy_score_migrated", true)
            .apply();
}
    }

public void showWordSearchMenu() {
    activity.stopTimer();
    content.removeAllViews();

    content.setOrientation(LinearLayout.VERTICAL);
    content.setPadding(dp(18), dp(15), dp(18), dp(20));

    // Top-left back arrow
android.widget.ImageButton backButton =
        new android.widget.ImageButton(activity);

backButton.setImageResource(
        android.R.drawable.ic_media_previous
);

backButton.setScaleX(1.3f);
backButton.setScaleY(1.3f);
backButton.setContentDescription("Back to Puzzle Menu");
backButton.setBackgroundColor(Color.TRANSPARENT);
backButton.setScaleType(
        android.widget.ImageView.ScaleType.CENTER_INSIDE
);

backButton.setOnClickListener(v ->
        activity.showPuzzleMenu()
);

LinearLayout.LayoutParams backParams =
        new LinearLayout.LayoutParams(100, 70);

backParams.gravity = Gravity.LEFT;

content.addView(backButton, backParams);

addTitle("🔎 Bible Word Search");
    addText(
            "Find the hidden Bible words by dragging across the letters.",
            15
    );

    addSpace(20);

    Button play = makeButton("▶ Continue Playing");
    play.setOnClickListener(v -> {
        int savedLevel = prefs.getInt("highest_level", 1);
        startLevel(Math.max(1, savedLevel - 1));
    });
    content.addView(play);

    addSpace(10);

    Button select = makeButton("📚 Choose a Category");
select.setOnClickListener(v -> showCategorySelection());
content.addView(select);
    addSpace(10);

    
}
    
private void showLevelSelection() {
    activity.stopTimer();
    content.removeAllViews();

    content.setOrientation(LinearLayout.VERTICAL);
    content.setPadding(dp(12), dp(10), dp(12), dp(15));

    // Top-left back arrow
android.widget.ImageButton backButton =
        new android.widget.ImageButton(activity);

backButton.setImageResource(
        android.R.drawable.ic_media_previous
);

backButton.setScaleX(1.3f);
backButton.setScaleY(1.3f);
backButton.setContentDescription("Back to Word Search Menu");
backButton.setBackgroundColor(Color.TRANSPARENT);
backButton.setScaleType(
        android.widget.ImageView.ScaleType.CENTER_INSIDE
);

backButton.setOnClickListener(v ->
        showWordSearchMenu()
);

LinearLayout.LayoutParams backParams =
        new LinearLayout.LayoutParams(100, 70);

backParams.gravity = Gravity.LEFT;

content.addView(backButton, backParams);

addTitle("📚 " + getCategoryName() + " Levels");
    android.widget.ScrollView scroll =
            new android.widget.ScrollView(activity);

    android.widget.GridLayout grid =
            new android.widget.GridLayout(activity);

    grid.setColumnCount(2);
grid.setUseDefaultMargins(false);

    int unlocked = getWordsForCategory().length;

    for (int i = 1; i <= getWordsForCategory().length; i++) {
        final int selectedLevel = i;
        boolean isUnlocked = i <= unlocked;

        Button card = makeButton(
        (isUnlocked ? "🔓 " : "🔒 ") +
        "Level " + ((currentCategory * 100) + i)
);
        card.setTextSize(17);
        card.setMinHeight(dp(82));

        card.setEnabled(isUnlocked);

        card.setAlpha(isUnlocked ? 1f : 0.65f);

        card.setOnClickListener(v ->
                startLevel(selectedLevel)
        );

        android.widget.GridLayout.LayoutParams params =
                new android.widget.GridLayout.LayoutParams();

        params.width = 0;
        params.height = dp(82);
        params.columnSpec =
                android.widget.GridLayout.spec(
                        (i - 1) % 2,
                        1,
                        1f
                );
        params.rowSpec =
                android.widget.GridLayout.spec(
                        (i - 1) / 2
                );

        params.setMargins(
                dp(6), dp(6), dp(6), dp(6)
        );

        grid.addView(card, params);
    }

    scroll.addView(grid);

    content.addView(
            scroll,
            new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    0,
                    1f
            )
    );
                    }
    private void showCategorySelection() {
    stopWordSearchTimer();
    activity.stopTimer();
    content.removeAllViews();

    content.setOrientation(LinearLayout.VERTICAL);
    content.setPadding(dp(18), dp(15), dp(18), dp(20));

    addBackButton();

    addTitle("📚 Choose a Category");
    addText(
            "Select the Bible Word Search challenge you want to play.",
            15
    );

    addSpace(20);

    Button beginnings = makeButton("🌱 Beginnings");
    beginnings.setOnClickListener(v -> {
        currentCategory = CATEGORY_BEGINNINGS;
        showLevelSelection();
    });
    content.addView(beginnings);

    addSpace(12);

    Button advancement = makeButton("🚀 Advancement");
    advancement.setOnClickListener(v -> {
        currentCategory = CATEGORY_ADVANCEMENT;
        showLevelSelection();
    });
    content.addView(advancement);

    addSpace(12);

    Button overcomers = makeButton("🏆 Overcomers");
    overcomers.setOnClickListener(v -> {
        currentCategory = CATEGORY_OVERCOMERS;
        showLevelSelection();
    });
    content.addView(overcomers);
    }
    private void playWordSearchSound(int soundResource) {

    android.media.MediaPlayer player =
            android.media.MediaPlayer.create(
                    activity,
                    soundResource
            );

    if (player != null) {
        player.setOnCompletionListener(
                android.media.MediaPlayer::release
        );
        player.start();
    }
    }
        

    private void startLevel(int selectedLevel) {
    stopWordSearchTimer();
    activity.stopTimer();

    categoryLevel = Math.max(1, selectedLevel);

    // Global level numbers:
    // Beginnings: 1–100
    // Advancement: 101–200
    // Overcomers: 201–300
    level = (currentCategory * 100) + categoryLevel;

    foundWords.clear();
    highlightedCells.clear();

    words = getWordsForCategory()[categoryLevel - 1].clone();

    // Set the challenge limits.
    if (currentCategory == CATEGORY_ADVANCEMENT) {
        remainingMoves = getMoveLimit(categoryLevel);
    }

    if (currentCategory == CATEGORY_OVERCOMERS) {
        remainingSeconds = getStartingSeconds(categoryLevel);
    }

    gridSize = categoryLevel <= 3 ? 8 :
            categoryLevel <= 6 ? 10 : 12;

    for (String word : words) {
        if (word.length() > gridSize) {
            gridSize = word.length() + 1;
        }
    }

    generateGrid();
    showGameScreen();
    }

    private void generateGrid() {
        grid = new char[gridSize][gridSize];

        Random random = new Random();

        for (int r = 0; r < gridSize; r++) {
            Arrays.fill(grid[r], ' ');
        }

        List<String> shuffled = new ArrayList<>(Arrays.asList(words));
        java.util.Collections.shuffle(shuffled);

        for (String word : shuffled) {
            boolean placed = false;

            for (int attempt = 0; attempt < 500 && !placed; attempt++) {
                int[] direction = directions[random.nextInt(directions.length)];

                int row = random.nextInt(gridSize);
                int col = random.nextInt(gridSize);

                int endR = row + direction[0] * (word.length() - 1);
                int endC = col + direction[1] * (word.length() - 1);

                if (endR < 0 || endR >= gridSize ||
                        endC < 0 || endC >= gridSize) {
                    continue;
                }

                boolean fits = true;

                for (int i = 0; i < word.length(); i++) {
                    char existing = grid[
                            row + direction[0] * i
                    ][
                            col + direction[1] * i
                    ];

                    if (existing != ' ' && existing != word.charAt(i)) {
                        fits = false;
                        break;
                    }
                }

                if (fits) {
                    for (int i = 0; i < word.length(); i++) {
                        grid[
                                row + direction[0] * i
                        ][
                                col + direction[1] * i
                        ] = word.charAt(i);
                    }

                    placed = true;
                }
            }
        }

        String alphabet = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";

        for (int r = 0; r < gridSize; r++) {
            for (int c = 0; c < gridSize; c++) {
                if (grid[r][c] == ' ') {
                    grid[r][c] = alphabet.charAt(
                            random.nextInt(alphabet.length())
                    );
                }
            }
        }
    }

    private void showGameScreen() {
        content.removeAllViews();
        content.setOrientation(LinearLayout.VERTICAL);
        content.setPadding(dp(10), dp(10), dp(10), dp(15));

        // Top-left back arrow
android.widget.ImageButton backButton =
        new android.widget.ImageButton(activity);

backButton.setImageResource(
        android.R.drawable.ic_media_previous
);

backButton.setScaleX(1.3f);
backButton.setScaleY(1.3f);
backButton.setContentDescription("Back to Word Search Menu");
backButton.setBackgroundColor(Color.TRANSPARENT);
backButton.setScaleType(
        android.widget.ImageView.ScaleType.CENTER_INSIDE
);

backButton.setOnClickListener(v ->
        showWordSearchMenu()
);

LinearLayout.LayoutParams backParams =
        new LinearLayout.LayoutParams(100, 70);

backParams.gravity = Gravity.LEFT;

content.addView(backButton, backParams);

addTitle(
        "🔎 " + getCategoryName()
        + " — Level " + level
);
        statusText = addText("", 16);
updateGameStatus();
        addSpace(10);

        addText("Find these words:", 17);

        wordsText = addText("", 15);
        updateWordsText();

        addSpace(10);

        gridView = new WordGridView(activity);

        LinearLayout.LayoutParams gridParams =
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        dp(350)
                );

        gridParams.gravity = Gravity.CENTER;
        content.addView(gridView, gridParams);

        addSpace(12);

        if (currentCategory == CATEGORY_OVERCOMERS) {
    startWordSearchTimer();
        }
    }
    
private void updateGameStatus() {

    String status = "Found: " + foundWords.size()
            + " / " + words.length;

    if (currentCategory == CATEGORY_ADVANCEMENT) {
        status += "\nMoves remaining: " + remainingMoves;
    }

    if (currentCategory == CATEGORY_OVERCOMERS) {
        status += "\nTime remaining: " + remainingSeconds + "s";
    }

    if (statusText != null) {
        statusText.setText(status);
    }
}
    
    

    private void updateWordsText() {
        StringBuilder builder = new StringBuilder();

        for (String word : words) {
            if (foundWords.contains(word)) {
                builder.append("✓ ").append(word).append("   ");
            } else {
                builder.append("• ").append(word).append("   ");
            }
        }

        wordsText.setText(builder.toString());
    }

    private void checkSelection() {
        if (startRow < 0 || endRow < 0) {
            return;
        }

        int rowDifference = endRow - startRow;
        int colDifference = endCol - startCol;

        if (rowDifference != 0 && colDifference != 0 &&
        Math.abs(rowDifference) != Math.abs(colDifference)) {

    playWordSearchSound(R.raw.answer_wrong);
    clearSelection();
    return;
        }

        int rowStep = Integer.compare(rowDifference, 0);
        int colStep = Integer.compare(colDifference, 0);

        int length = Math.max(
                Math.abs(rowDifference),
                Math.abs(colDifference)
        ) + 1;

        StringBuilder selected = new StringBuilder();
        List<String> cells = new ArrayList<>();

        for (int i = 0; i < length; i++) {
            int r = startRow + rowStep * i;
            int c = startCol + colStep * i;

            if (r < 0 || r >= gridSize || c < 0 || c >= gridSize) {
                clearSelection();
                return;
            }

            selected.append(grid[r][c]);
            cells.add(r + "," + c);
        }

        String result = selected.toString();
        String reversed = selected.reverse().toString();

        String matchedWord = null;

        for (String word : words) {
            if (!foundWords.contains(word) &&
                    (word.equals(result) || word.equals(reversed))) {
                matchedWord = word;
                break;
            }
        }
if (currentCategory == CATEGORY_ADVANCEMENT) {
    remainingMoves--;
    updateGameStatus();
    }
        if (matchedWord != null) {
    foundWords.add(matchedWord);
    highlightedCells.addAll(cells);

    // Refresh the word list so the checkmark appears.
    updateWordsText();

    updateGameStatus();
            String rewardKey =
        "level_" + level + "_word_" + matchedWord;
boolean alreadyRewarded =
        prefs.getBoolean(rewardKey, false);

if (!alreadyRewarded) {

    score += 10;
    activity.totalPoints += 10;

    prefs.edit()
            .putBoolean(rewardKey, true)
            .putInt("total_score", score)
            .apply();

    activity.prefs.edit()
            .putInt("totalPoints", activity.totalPoints)
            .apply();

    Toast.makeText(
            activity,
            "Correct! +10 points",
            Toast.LENGTH_SHORT
    ).show();

} else {

    Toast.makeText(
            activity,
            "Correct! This word has already been rewarded.",
            Toast.LENGTH_SHORT
    ).show();
                }

            gridView.invalidate();


if (foundWords.size() == words.length) {
    completeLevel();
} else {

    if (currentCategory == CATEGORY_OVERCOMERS) {
        remainingSeconds += 5;
        startWordSearchTimer();

        Toast.makeText(
                activity,
                "+5 seconds bonus!",
                Toast.LENGTH_SHORT
        ).show();
    }

    playWordSearchSound(R.raw.answer_correct);
}
            
        } else {
    playWordSearchSound(R.raw.answer_wrong);

    Toast.makeText(
            activity,
            "That selection is not a target word. Try again!",
            Toast.LENGTH_SHORT
    ).show();
        }
        if (currentCategory == CATEGORY_ADVANCEMENT
        && remainingMoves <= 0
        && foundWords.size() < words.length) {
    clearSelection();
    showOutOfMovesScreen();
    return;
        }
    }

    private void clearSelection() {
        startRow = -1;
        startCol = -1;
        endRow = -1;
        endCol = -1;

        if (gridView != null) {
            gridView.invalidate();
        }
    }
    
private void showTimeUpScreen() {

    stopWordSearchTimer();
    activity.stopTimer();

    content.removeAllViews();
    content.setOrientation(LinearLayout.VERTICAL);
    content.setGravity(Gravity.CENTER);
    content.setPadding(dp(24), dp(20), dp(24), dp(20));

    LinearLayout card = new LinearLayout(activity);
    card.setOrientation(LinearLayout.VERTICAL);
    card.setGravity(Gravity.CENTER);
    card.setPadding(dp(24), dp(30), dp(24), dp(30));

    GradientDrawable cardBackground = new GradientDrawable();
    cardBackground.setColor(purple);
    cardBackground.setCornerRadius(dp(20));
    cardBackground.setStroke(dp(2), gold);
    card.setBackground(cardBackground);

    TextView heading = new TextView(activity);
    heading.setText("⏰ TIME'S UP!");
    heading.setTextColor(gold);
    heading.setTextSize(26);
    heading.setTypeface(null, Typeface.BOLD);
    heading.setGravity(Gravity.CENTER);
    card.addView(heading);

    addDialogSpace(card, 18);

    TextView message = new TextView(activity);
    message.setText(
            "The time has run out!\\n\\n" +
            "You found " + foundWords.size() +
            " out of " + words.length + " words."
    );
    message.setTextColor(white);
    message.setTextSize(17);
    message.setGravity(Gravity.CENTER);
    card.addView(message);

    addDialogSpace(card, 25);

    Button retryButton = makeButton("↻ Retry Level");
    card.addView(
            retryButton,
            new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    dp(52)
            )
    );

    addDialogSpace(card, 12);

    Button backButton = makeButton("Back to Levels");
    card.addView(
            backButton,
            new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    dp(52)
            )
    );

    retryButton.setOnClickListener(v ->
            startLevel(categoryLevel)
    );

    backButton.setOnClickListener(v ->
            showLevelSelection()
    );

    content.addView(
            card,
            new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
            )
    );
}
    
private void showOutOfMovesScreen() {

    stopWordSearchTimer();
    activity.stopTimer();

    content.removeAllViews();
    content.setOrientation(LinearLayout.VERTICAL);
    content.setGravity(Gravity.CENTER);
    content.setPadding(dp(24), dp(20), dp(24), dp(20));

    LinearLayout card = new LinearLayout(activity);
    card.setOrientation(LinearLayout.VERTICAL);
    card.setGravity(Gravity.CENTER);
    card.setPadding(dp(24), dp(30), dp(24), dp(30));

    GradientDrawable cardBackground = new GradientDrawable();
    cardBackground.setColor(purple);
    cardBackground.setCornerRadius(dp(20));
    cardBackground.setStroke(dp(2), gold);
    card.setBackground(cardBackground);

    TextView heading = new TextView(activity);
    heading.setText("⚠️ OUT OF MOVES!");
    heading.setTextColor(gold);
    heading.setTextSize(26);
    heading.setTypeface(null, Typeface.BOLD);
    heading.setGravity(Gravity.CENTER);
    card.addView(heading);

    addDialogSpace(card, 18);

    TextView message = new TextView(activity);
    message.setText(
            "You have used all your moves!\\n\\n" +
            "You found " + foundWords.size() +
            " out of " + words.length + " words."
    );
    message.setTextColor(white);
    message.setTextSize(17);
    message.setGravity(Gravity.CENTER);
    card.addView(message);

    addDialogSpace(card, 25);

    Button retryButton = makeButton("↻ Retry Level");
    card.addView(
            retryButton,
            new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    dp(52)
            )
    );

    addDialogSpace(card, 12);

    Button backButton = makeButton("Back to Levels");
    card.addView(
            backButton,
            new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    dp(52)
            )
    );

    retryButton.setOnClickListener(v ->
            startLevel(categoryLevel)
    );

    backButton.setOnClickListener(v ->
            showLevelSelection()
    );

    content.addView(
            card,
            new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
            )
    );
}
    
    

    

private void completeLevel() {

    stopWordSearchTimer();
    activity.stopTimer();

    playWordSearchSound(R.raw.level_complete);

    int maxLevel = getWordsForCategory().length;
    int nextCategoryLevel = categoryLevel + 1;
    int nextGlobalLevel = (currentCategory * 100) + nextCategoryLevel;

    // Save progress independently for this category.
    int highestUnlocked =
            prefs.getInt(getCategoryProgressKey(), 1);

    int nextUnlocked = Math.min(
            maxLevel,
            Math.max(highestUnlocked, nextCategoryLevel)
    );

    prefs.edit()
            .putInt(getCategoryProgressKey(), nextUnlocked)
            .apply();

    // Create the congratulatory card.
    LinearLayout card = new LinearLayout(activity);
    card.setOrientation(LinearLayout.VERTICAL);
    card.setGravity(Gravity.CENTER);
    card.setPadding(
            dp(24), dp(25), dp(24), dp(22)
    );

    GradientDrawable cardBackground = new GradientDrawable();
    cardBackground.setColor(purple);
    cardBackground.setCornerRadius(dp(20));
    cardBackground.setStroke(dp(2), gold);
    card.setBackground(cardBackground);

    TextView heading = new TextView(activity);
    heading.setText("🏆 LEVEL COMPLETED!");
    heading.setTextColor(gold);
    heading.setTextSize(23);
    heading.setTypeface(null, Typeface.BOLD);
    heading.setGravity(Gravity.CENTER);
    card.addView(heading);

    addDialogSpace(card, 14);

    TextView message = new TextView(activity);
    message.setText(
            "🎉 Excellent work!\n\n" +
            "You found all " + words.length +
            " hidden Bible words!"
    );
    message.setTextColor(white);
    message.setTextSize(17);
    message.setGravity(Gravity.CENTER);
    card.addView(message);

    addDialogSpace(card, 16);

    TextView unlockMessage = new TextView(activity);

    unlockMessage.setText(
            categoryLevel < maxLevel
                    ? "🔓 Level " + nextGlobalLevel +
                      " is now unlocked!\n\n" +
                      "Keep growing in the Word!"
                    : "👑 You have completed all " +
                      maxLevel + " levels in " +
                      getCategoryName() + "!"
    );

    unlockMessage.setTextColor(gold);
    unlockMessage.setTextSize(16);
    unlockMessage.setGravity(Gravity.CENTER);
    card.addView(unlockMessage);

    addDialogSpace(card, 22);

    Button continueButton = makeButton(
            categoryLevel < maxLevel
                    ? "▶ Next Level"
                    : "Back to Word Search"
    );

    card.addView(
            continueButton,
            new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    dp(52)
            )
    );

    AlertDialog dialog =
            new AlertDialog.Builder(activity)
                    .setView(card)
                    .setCancelable(false)
                    .create();

    continueButton.setOnClickListener(v -> {
        dialog.dismiss();

        if (categoryLevel < maxLevel) {
            startLevel(nextCategoryLevel);
        } else {
            showWordSearchMenu();
        }
    });

    dialog.show();

    if (dialog.getWindow() != null) {
        dialog.getWindow().setBackgroundDrawableResource(
                android.R.color.transparent
        );
    }
}
    

    

    
private void addDialogSpace(LinearLayout layout, int height) {
    View space = new View(activity);

    layout.addView(
            space,
            new LinearLayout.LayoutParams(
                    1,
                    dp(height)
            )
    );
}
    

    private class WordGridView extends View {

        private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);

        private float cellSize;
        private float offsetX;
        private float offsetY;

        public WordGridView(Context context) {
            super(context);
            setBackgroundColor(purple);
        }

        @Override
        protected void onDraw(Canvas canvas) {
            super.onDraw(canvas);

            float available = Math.min(
                    getWidth() - dp(8),
                    getHeight() - dp(8)
            );

            cellSize = available / gridSize;

            offsetX = (getWidth() - cellSize * gridSize) / 2f;
            offsetY = (getHeight() - cellSize * gridSize) / 2f;

            paint.setTextAlign(Paint.Align.CENTER);
            paint.setTypeface(Typeface.create(
                    Typeface.DEFAULT,
                    Typeface.BOLD
            ));

            paint.setTextSize(cellSize * 0.48f);

            for (int r = 0; r < gridSize; r++) {
                for (int c = 0; c < gridSize; c++) {

                    float left = offsetX + c * cellSize;
                    float top = offsetY + r * cellSize;

                    String key = r + "," + c;

                    if (highlightedCells.contains(key)) {
                        paint.setColor(gold);
                    } else {
                        paint.setColor(Color.rgb(65, 57, 91));
                    }

                    canvas.drawRoundRect(
                            left + dp(1),
                            top + dp(1),
                            left + cellSize - dp(1),
                            top + cellSize - dp(1),
                            dp(5),
                            dp(5),
                            paint
                    );

                    paint.setColor(white);

                    float textY = top + cellSize / 2f
                            - (paint.ascent() + paint.descent()) / 2f;

                    canvas.drawText(
                            String.valueOf(grid[r][c]),
                            left + cellSize / 2f,
                            textY,
                            paint
                    );
                }
            }

            drawCurrentSelection(canvas);
        }

        private void drawCurrentSelection(Canvas canvas) {
            if (startRow < 0 || endRow < 0) {
                return;
            }

            paint.setColor(Color.argb(110, 184, 134, 11));
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(dp(3));

            float x1 = offsetX + startCol * cellSize + cellSize / 2f;
            float y1 = offsetY + startRow * cellSize + cellSize / 2f;

            float x2 = offsetX + endCol * cellSize + cellSize / 2f;
            float y2 = offsetY + endRow * cellSize + cellSize / 2f;

            canvas.drawLine(x1, y1, x2, y2, paint);

            paint.setStyle(Paint.Style.FILL);
        }

        @Override
        public boolean onTouchEvent(MotionEvent event) {
            float x = event.getX();
            float y = event.getY();

            int col = (int) ((x - offsetX) / cellSize);
            int row = (int) ((y - offsetY) / cellSize);

            if (row < 0 || row >= gridSize ||
                    col < 0 || col >= gridSize) {
                return true;
            }

            if (event.getAction() == MotionEvent.ACTION_DOWN) {
                startRow = row;
                startCol = col;
                endRow = row;
                endCol = col;
                invalidate();
                return true;
            }

            if (event.getAction() == MotionEvent.ACTION_MOVE) {
                endRow = row;
                endCol = col;
                invalidate();
                return true;
            }

            if (event.getAction() == MotionEvent.ACTION_UP) {
                endRow = row;
                endCol = col;
                checkSelection();
                return true;
            }

            return true;
        }
    }

    private void addBackButton() {
        Button back = makeButton("⬅️ Back");
        back.setOnClickListener(v -> activity.showPuzzleMenu());
        content.addView(back);
    }

    private void addTitle(String text) {
        TextView title = new TextView(activity);
        title.setText(text);
        title.setTextSize(24);
        title.setTextColor(gold);
        title.setTypeface(null, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);
        title.setPadding(0, dp(12), 0, dp(12));
        content.addView(title);
    }

    private TextView addText(String text, int size) {
        TextView view = new TextView(activity);
        view.setText(text);
        view.setTextSize(size);
        view.setTextColor(white);
        view.setPadding(dp(5), dp(5), dp(5), dp(5));
        content.addView(view);
        return view;
    }

    private Button makeButton(String text) {
        Button button = new Button(activity);
        button.setText(text);
        button.setTextColor(gold);
        button.setTextSize(15);

        GradientDrawable background = new GradientDrawable();
        background.setColor(purple);
        background.setCornerRadius(dp(12));
        background.setStroke(dp(1), gold);

        button.setBackground(background);
        button.setAllCaps(false);

        return button;
    }

    private void addSpace(int height) {
        View space = new View(activity);
        content.addView(
                space,
                new LinearLayout.LayoutParams(
                        1,
                        dp(height)
                )
        );
    }

    private int dp(float value) {
        return (int) (value *
                activity.getResources()
                        .getDisplayMetrics().density);
    }
                          }
                                                
