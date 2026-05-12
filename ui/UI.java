package ui;

public class UI {
    public static final String RESET  = "\033[0m";
    public static final String BOLD   = "\033[1m";
    public static final String RED    = "\033[91m";
    public static final String GREEN  = "\033[92m";
    public static final String YELLOW = "\033[93m";
    public static final String BLUE   = "\033[94m";
    public static final String CYAN   = "\033[96m";
    public static final String GRAY   = "\033[90m";

    public static String red(String s)        { return RED + s + RESET; }
    public static String green(String s)      { return GREEN + s + RESET; }
    public static String blue(String s)       { return BLUE + s + RESET; }
    public static String cyan(String s)       { return CYAN + s + RESET; }
    public static String yellow(String s)     { return YELLOW + s + RESET; }
    public static String gray(String s)       { return GRAY + s + RESET; }
    public static String bold(String s)       { return BOLD + s + RESET; }
    public static String boldCyan(String s)   { return BOLD + CYAN + s + RESET; }
    public static String boldYellow(String s) { return BOLD + YELLOW + s + RESET; }
    public static String boldRed(String s)    { return BOLD + RED + s + RESET; }
    public static String boldGreen(String s)  { return BOLD + GREEN + s + RESET; }
}
