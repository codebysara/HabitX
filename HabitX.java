mport java.util.Scanner;

/**
 * HABITX: A Rule-Based Student Habit Analysis System
 * Enhanced with Inheritance, Polymorphism, and Validation
 */

// Base class for all habits (for inheritance)
class BaseHabit {


    String name;
    int score;
    static final int MIN_SCORE = 0;
    static final int MAX_SCORE = 100;

    // Parameterized Constructor
    public BaseHabit(String name, int initialScore) {
        this.name = name;
        this.score = initialScore;
    }

    // Method to update score with boundary checking
    public void updateScore(int change) {
        score += change;
        if (score > MAX_SCORE) {
            score = MAX_SCORE;
        }
        if (score < MIN_SCORE) {
            score = MIN_SCORE;
        }
    }

    // Getter methods
    public String getName() {
        return name;
    }

    public int getScore() {
        return score;
    }

    // Method to determine habit status based on score
    public String getStatus() {
        if (score >= 80) {
            return "Excellent";
        } else if (score >= 60) {
            return "Good";
        } else if (score >= 40) {
            return "Average";
        } else if (score >= 20) {
            return "Poor";
        } else {
            return "Critical";
        }
    }

    // Method overloading (Static Polymorphism) - display with different parameters
    public void displayHabit() {
        System.out.printf("%-25s : %3d/100 (%s)\n", name, score, getStatus());
    }

    // Overloaded method - display with custom format
    public void displayHabit(boolean detailed) {
        if (detailed) {
            System.out.printf("%-25s : %3d/100 (%s) [Min: %d, Max: %d]\n",
                    name, score, getStatus(), MIN_SCORE, MAX_SCORE);
        } else {
            displayHabit();
        }
    }
}

// Habit class extending BaseHabit (Inheritance)
class Habit extends BaseHabit {

    // Constructor
    public Habit(String name, int initialScore) {
        super(name, initialScore);
    }

    // Method overriding (Runtime Polymorphism)
    @Override
    public String getStatus() {
        // Enhanced status with emojis
        if (score >= 80) {
            return "Excellent ⭐";
        } else if (score >= 60) {
            return "Good ✓";
        } else if (score >= 40) {
            return "Average →";
        } else if (score >= 20) {
            return "Poor ⚠";
        } else {
            return "Critical ❌";
        }
    }
}

// Specialized habit types (Inheritance demonstration)
class StudyHabit extends Habit {
    public StudyHabit(int initialScore) {
        super("Study Discipline", initialScore);
    }
}

class FocusHabit extends Habit {
    public FocusHabit(int initialScore) {
        super("Focus and Attention", initialScore);
    }
}

class HealthHabit extends Habit {
    public HealthHabit(int initialScore) {
        super("Health and Energy", initialScore);
    }
}

class TimeManagementHabit extends Habit {
    public TimeManagementHabit(int initialScore) {
        super("Time Management", initialScore);
    }
}

// Scenario class representing decision-making situations for each day
class Scenario {
    String description;
    String[] options;
    int[][] impacts;

    public Scenario(String description, String[] options, int[][] impacts) {
        this.description = description;
        this.options = options;
        this.impacts = impacts;
    }

    public void displayScenario(int dayNumber) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("DAY " + dayNumber);
        System.out.println("=".repeat(60));
        System.out.println(description);
        System.out.println("\nYour Options:");
        for (int i = 0; i < options.length; i++) {
            System.out.println((i + 1) + ". " + options[i]);
        }
    }

    public int[] getImpacts(int choice) {
        if (choice >= 0 && choice < impacts.length) {
            return impacts[choice];
        }
        return new int[4];
    }

    public int getOptionCount() {
        return options.length;
    }

    public boolean isPositiveChoice(int choice) {
        if (choice >= 0 && choice < impacts.length) {
            int[] impact = impacts[choice];
            for (int i = 0; i < impact.length; i++) {
                if (impact[i] > 0) {
                    return true;
                }
            }
        }
        return false;
    }
}

// Main HABITX System Class
class HABITX {
    Habit[] habits;
    Scenario[] scenarios;
    Scanner scanner;
    static final int HABIT_COUNT = 4;
    int totalDays;
    int currentStreak;
    int longestStreak;

    public HABITX() {
        scanner = new Scanner(System.in);
        currentStreak = 0;
        longestStreak = 0;
        initializeHabits();
    }
    boolean dataAvailable = false;
    enum UserRole {
        STUDENT,
        MENTOR
    }
    UserRole role;

    public void selectRole() {
        System.out.println("Select role:");
        System.out.println("1. Student");
        System.out.println("2. Mentor");

        int choice = getValidatedIntInput(1, 2, "Enter choice: ");
        role = (choice == 1) ? UserRole.STUDENT : UserRole.MENTOR;
    }
    public void mentorView() {
        if (!dataAvailable) {
            System.out.println("No student data available yet.");
            System.out.println("Please wait until the student completes the analysis.");
            return;
        }

        System.out.println("\n===== MENTOR VIEW MODE =====");
        generateFinalVerdict();
    }

    // Using specialized habit classes (Inheritance)
    public void initializeHabits() {
        habits = new Habit[HABIT_COUNT];
        habits[0] = new StudyHabit(50);
        habits[1] = new FocusHabit(50);
        habits[2] = new HealthHabit(50);
        habits[3] = new TimeManagementHabit(50);
    }

    // Input validation method with boundary checking
    int getValidatedIntInput(int min, int max, String prompt) {
        int value = -1;
        boolean valid = false;

        while (!valid) {
            System.out.print(prompt);

            if (scanner.hasNextInt()) {
                value = scanner.nextInt();
                if (value >= min && value <= max) {
                    valid = true;
                } else {
                    System.out.println("Invalid input. Please enter a number between " + min + " and " + max + ".");
                }
            } else {
                System.out.println("Invalid input. Please enter a valid number.");
                scanner.next();
            }
        }
        return value;
    }

    public void selectDuration() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SELECT ANALYSIS DURATION");
        System.out.println("=".repeat(60));
        System.out.println("Enter the number of days you want to track your habits:");
        System.out.println("(You can choose any number from 1 to 100 days)");
        System.out.println("\nSuggested durations:");
        System.out.println("  - 7 days (1 week)");
        System.out.println("  - 14 days (2 weeks)");
        System.out.println("  - 21 days (habit formation period)");
        System.out.println("  - 30 days (1 month)");

        totalDays = getValidatedIntInput(1, 100, "\nEnter number of days (1-100): ");

        System.out.println("\nYou selected: " + totalDays + " day(s)");
        if (totalDays > 7) {
            System.out.println("Note: The system will cycle through 7 base scenarios.");
        }
        System.out.println("Your habit tracking journey begins now!");
    }

    public void initializeScenarios() {
        scenarios = new Scenario[7];

        scenarios[0] = new Scenario(
                "It is 7:00 AM. Your first class starts at 9:00 AM.\nHow do you begin your day?",
                new String[] {
                        "Wake up immediately, exercise, and have a proper breakfast",
                        "Snooze alarm and wake up at 8:30 AM, skip breakfast",
                        "Wake up at 8:00 AM, take a quick shower and leave",
                        "Continue sleeping and skip the morning class"
                },
                new int[][] {
                        {5, 5, 10, 5},
                        {-5, -5, -10, -5},
                        {0, 0, -5, 0},
                        {-15, -10, -5, -15}
                }
        );

        scenarios[1] = new Scenario(
                "During lecture, your phone buzzes with multiple social media notifications.\nHow do you respond?",
                new String[] {
                        "Keep phone in bag, focus on lecture and take notes",
                        "Quickly glance at phone and return attention to lecture",
                        "Check phone periodically while partially listening",
                        "Engage with phone throughout the class session"
                },
                new int[][] {
                        {10, 10, 0, 5},
                        {0, -5, 0, 0},
                        {-5, -10, 0, -5},
                        {-10, -15, 0, -10}
                }
        );

        scenarios[2] = new Scenario(
                "You receive an assignment with a deadline of three days from now.\nWhen do you begin working on it?",
                new String[] {
                        "Start today and work systematically over three days",
                        "Begin tomorrow with planned breaks",
                        "Start the night before the deadline",
                        "Request a peer's completed work to replicate"
                },
                new int[][] {
                        {15, 5, 5, 15},
                        {5, 0, 0, 5},
                        {-5, -10, -10, -10},
                        {-20, -5, 0, -15}
                }
        );

        scenarios[3] = new Scenario(
                "Friends invite you to join a study group session for tomorrow's test.\nWhat is your response?",
                new String[] {
                        "Participate actively and contribute to group learning",
                        "Attend primarily to benefit from others' explanations",
                        "Decline respectfully and study independently at home",
                        "Decline and spend time on entertainment instead"
                },
                new int[][] {
                        {10, 5, 0, 10},
                        {5, 0, 0, 5},
                        {10, 10, 0, 5},
                        {-15, -10, 5, -15}
                }
        );

        scenarios[4] = new Scenario(
                "It is 11:00 PM. You have classes scheduled at 9:00 AM tomorrow.\nHow do you utilize this time?",
                new String[] {
                        "Sleep early after brief review of tomorrow's topics",
                        "Watch one episode of a series before sleeping",
                        "Study intensively until 2:00 AM for tomorrow's class",
                        "Remain awake throughout the night for gaming or browsing"
                },
                new int[][] {
                        {5, 5, 10, 5},
                        {0, -5, -5, 0},
                        {5, -5, -10, 0},
                        {-10, -10, -15, -10}
                }
        );

        scenarios[5] = new Scenario(
                "While studying, you experience a strong urge to check social media.\nHow do you manage this distraction?",
                new String[] {
                        "Use application blocker and maintain focus throughout session",
                        "Check once every thirty minutes as a scheduled break",
                        "Keep phone accessible and check frequently",
                        "Yield to distraction and browse for extended duration"
                },
                new int[][] {
                        {10, 15, 0, 10},
                        {5, 5, 0, 5},
                        {-5, -10, 0, -5},
                        {-15, -20, -5, -15}
                }
        );

        scenarios[6] = new Scenario(
                "It is the end of the week. Upcoming tests are scheduled in two weeks.\nHow do you prepare and plan ahead?",
                new String[] {
                        "Create detailed study schedule and begin systematic revision",
                        "Identify important topics and practice problem-solving",
                        "Plan to intensively study during the final week only",
                        "Rely on previous notes without structured preparation"
                },
                new int[][] {
                        {20, 15, 5, 20},
                        {10, 5, 0, 10},
                        {-5, -10, -5, -10},
                        {-20, -15, 0, -20}
                }
        );
    }

    public void displayWelcome() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("                    HABITX");
        System.out.println("          Student Habit Analysis System");
        System.out.println("=".repeat(60));
        System.out.println("\nThis system analyzes student habits through decision-making");
        System.out.println("scenarios over a customizable period.");
        System.out.println("\nFour habit dimensions are tracked:");
        System.out.println("  1. Study Discipline");
        System.out.println("  2. Focus and Attention");
        System.out.println("  3. Health and Energy");
        System.out.println("  4. Time Management");
        System.out.println("\nEach decision impacts these habit scores.");
        System.out.println("Maintain positive streaks for motivational rewards!");
        System.out.println("=".repeat(60));
    }

    // Validated user choice with boundary checking
    public int getUserChoice(int maxOptions) {
        return getValidatedIntInput(1, maxOptions, "\nEnter your choice (1-" + maxOptions + "): ") - 1;
    }

    public void applyImpacts(int[] impacts) {
        for (int i = 0; i < HABIT_COUNT; i++) {
            habits[i].updateScore(impacts[i]);
        }
    }

    public void updateStreak(boolean isPositive) {
        if (isPositive) {
            currentStreak++;
            if (currentStreak > longestStreak) {
                longestStreak = currentStreak;
            }
        } else {
            currentStreak = 0;
        }
    }

    public void displayStreakStatus() {
        System.out.println("\n" + "-".repeat(60));

        if (currentStreak >= 3) {
            System.out.println("🔥 STREAK ACTIVE: " + currentStreak + " consecutive positive days! 🔥");

            if (currentStreak == 3) {
                System.out.println("Great start! You've begun building a positive habit streak!");
            } else if (currentStreak >= 5 && currentStreak < 7) {
                System.out.println("Fantastic! Your consistency is paying off. Keep going!");
            } else if (currentStreak >= 7) {
                System.out.println("AMAZING! One week streak! You're a habit champion!");
            }

            System.out.println("Longest Streak: " + longestStreak + " days");
        } else if (currentStreak > 0) {
            System.out.println("Current positive responses: " + currentStreak + " day(s)");
            System.out.println("Keep making positive choices to start a streak! (3+ days needed)");
        } else {
            System.out.println("⚠️  STREAK BROKEN!");
            System.out.println("Your previous streak has ended. Start fresh with positive choices!");
            if (longestStreak > 0) {
                System.out.println("Your longest streak was: " + longestStreak + " days");
            }
        }

        System.out.println("-".repeat(60));
    }

    public void displayCurrentAnalysis(int dayNumber) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("CURRENT HABIT ANALYSIS - DAY " + dayNumber);
        System.out.println("=".repeat(60));

        System.out.println("\nCurrent Habit Scores:");
        System.out.println("-".repeat(60));
        for (int i = 0; i < HABIT_COUNT; i++) {
            habits[i].displayHabit(); // Runtime polymorphism - calls overridden method
        }
        System.out.println("-".repeat(60));

        double avgScore = calculateAverageScore();
        String overallGrade = getOverallGrade(avgScore);

        System.out.println("\nCurrent Performance:");
        System.out.printf("Average Score : %.2f/100\n", avgScore);
        System.out.println("Current Grade : " + overallGrade);

        displayStreakStatus();

        System.out.println("=".repeat(60));
    }

    public double calculateAverageScore() {
        int total = 0;
        for (int i = 0; i < HABIT_COUNT; i++) {
            total += habits[i].getScore();
        }
        return (double) total / HABIT_COUNT;
    }

    public String getOverallGrade(double avgScore) {
        if (avgScore >= 80) {
            return "Excellent";
        } else if (avgScore >= 60) {
            return "Good";
        } else if (avgScore >= 40) {
            return "Average";
        } else if (avgScore >= 20) {
            return "Poor";
        } else {
            return "Critical";
        }
    }

    public int findWeakestHabit() {
        int minScore = habits[0].getScore();
        int weakestIndex = 0;

        for (int i = 1; i < HABIT_COUNT; i++) {
            if (habits[i].getScore() < minScore) {
                minScore = habits[i].getScore();
                weakestIndex = i;
            }
        }

        return weakestIndex;
    }

    public void generateFinalVerdict() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("          FINAL EVALUATION - DAY " + totalDays);
        System.out.println("=".repeat(60));

        System.out.println("\nFINAL HABIT SUMMARY:");
        System.out.println("-".repeat(60));
        for (int i = 0; i < HABIT_COUNT; i++) {
            habits[i].displayHabit();
        }
        System.out.println("-".repeat(60));

        double avgScore = calculateAverageScore();
        String overallGrade = getOverallGrade(avgScore);

        System.out.println("\nOVERALL HABIT GRADE:");
        System.out.println("-".repeat(60));
        System.out.printf("Average Score : %.2f/100\n", avgScore);
        System.out.println("Overall Grade : " + overallGrade);
        System.out.println("-".repeat(60));

        System.out.println("\nSTREAK STATISTICS:");
        System.out.println("-".repeat(60));
        System.out.println("Final Streak: " + currentStreak + " days");
        System.out.println("Longest Streak: " + longestStreak + " days");
        System.out.println("-".repeat(60));

        generateFinalSuggestion();
        generateCompoundSuggestion();

        System.out.println("\n" + "=".repeat(60));
        System.out.println("End of HABITX Analysis");
        System.out.println("=".repeat(60));
    }

    public void generateFinalSuggestion() {
        int weakestIndex = findWeakestHabit();

        System.out.println("\nFINAL SUGGESTION:");
        System.out.println("-".repeat(60));
        System.out.println("Area Requiring Attention: " + habits[weakestIndex].getName());
        System.out.println();

        switch (weakestIndex) {
            case 0:
                System.out.println("Your Study Discipline requires improvement.");
                System.out.println("Establishing a consistent daily study routine and beginning");
                System.out.println("assignments early will significantly enhance academic performance.");
                break;
            case 1:
                System.out.println("Your Focus and Attention need strengthening.");
                System.out.println("Minimize distractions during study sessions and practice");
                System.out.println("concentration techniques to improve learning efficiency.");
                break;
            case 2:
                System.out.println("Your Health and Energy levels require attention.");
                System.out.println("Prioritize adequate sleep, regular exercise, and proper nutrition");
                System.out.println("to sustain optimal cognitive and physical performance.");
                break;
            case 3:
                System.out.println("Your Time Management needs improvement.");
                System.out.println("Create structured schedules, set priorities, and avoid procrastination");
                System.out.println("to maximize productivity and reduce last-minute stress.");
                break;
        }
        System.out.println("-".repeat(60));
    }

    public void generateCompoundSuggestion() {
        System.out.println("\nLONG-TERM IMPACT PROJECTION:");
        System.out.println("-".repeat(60));

        double avgScore = calculateAverageScore();

        if (avgScore >= 70) {
            System.out.println("Maintaining your current positive habits will compound over time,");
            System.out.println("leading to consistent academic excellence, reduced stress, and");
            System.out.println("improved overall well-being in the long term.");
        } else if (avgScore >= 50) {
            System.out.println("Small improvements in your daily choices will compound significantly.");
            System.out.println("Over months and years, these incremental changes will transform");
            System.out.println("your academic performance and personal development trajectory.");
        } else {
            System.out.println("Urgent intervention is recommended. Current habits, if continued,");
            System.out.println("may lead to compounding negative effects on academic performance,");
            System.out.println("health, and future opportunities. Immediate positive changes are crucial.");
        }

        System.out.println("-".repeat(60));
    }

    // Method with validation for proceed/analyze choice
    public boolean askToProceedOrAnalyze() {
        System.out.println("\nWhat would you like to do?");
        System.out.println("1. Continue to next day");
        System.out.println("2. View current analysis");

        int choice = getValidatedIntInput(1, 2, "Enter your choice (1-2): ");
        return choice == 1;
    }


    public void runSimulation() {

        displayWelcome();
        selectDuration();
        initializeScenarios();

        for (int day = 1; day <= totalDays; day++) {
            int scenarioIndex = (day - 1) % 7;
            Scenario currentScenario = scenarios[scenarioIndex];

            currentScenario.displayScenario(day);
            int userChoice = getUserChoice(currentScenario.getOptionCount());

            int[] impacts = currentScenario.getImpacts(userChoice);
            applyImpacts(impacts);

            boolean isPositive = currentScenario.isPositiveChoice(userChoice);
            updateStreak(isPositive);

            if (day < totalDays) {
                boolean proceed = askToProceedOrAnalyze();
                if (!proceed) {
                    displayCurrentAnalysis(day);
                }
            }
        }

        generateFinalVerdict();
        dataAvailable = true;

    }
}

// Main class
class HabitXSystem {
    public static void main(String[] args) {
        HABITX system = new HABITX();
        system.runSimulation();

        Scanner sc = new Scanner(System.in);
        int choice = -1;
        boolean valid = false;

        System.out.println("\nDo you want to enter Mentor mode?");
        System.out.println("1. Yes");
        System.out.println("2. No");

        while (!valid) {
            System.out.print("Enter your choice (1-2): ");

            if (sc.hasNextInt()) {
                choice = sc.nextInt();
                if (choice == 1 || choice == 2) {
                    valid = true;
                } else {
                    System.out.println("Invalid choice. Please enter 1 or 2 only.");
                }
            } else {
                System.out.println("Invalid input. Please enter a number.");
                sc.next(); // clear invalid input
            }
        }

        if (choice == 1) {
            system.mentorView();
        }


    }


}
