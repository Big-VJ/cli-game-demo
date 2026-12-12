import java.util.Locale;
import java.util.Scanner;
import java.util.Random;


public class Main {
    public static void typeWriter(String text)
            throws InterruptedException {

        for (int i = 0; i < text.length(); i++) {
            System.out.print(text.charAt(i));
            Thread.sleep(25);
        }
    }
    public static void main(String[] args) throws InterruptedException{

        // CLI-Based Game
        // Hello from Dev

        Scanner input = new Scanner(System.in);
        Random rand = new Random();

        typeWriter("**[CLASSIFIED // UMBRELLA INTERNAL ARCHIVES]**\n" +
                "\n" +
                "**PROJECT OUROBOROS-X**\n" +
                "**LOCATION: USS ARMAGEDDON // HIVE-ZERO ORBITAL RESEARCH FACILITY**\n" +
                "**STATUS: CONTAINMENT COMPROMISED**\n" +
                "\n" +
                "For 11 years, Hive-Zero operated as Umbrella Corporation's most classified orbital research facility.\n" +
                "Under the supervision of Dr. Alexander Voss, Director of Advanced Biological Research, the station developed PROJECT OUROBOROS-X, \na revolutionary biological agent designed to accelerate cellular regeneration and eliminate human mortality.\n" +
                "The research was considered Umbrella's greatest scientific achievement.\n" +
                "\n" +
                "Until its final testing phase.\n" +
                "Voss discovered that Ouroboros-X was fundamentally unstable. Its regenerative properties came at the cost of irreversible biological mutations. \nHe submitted multiple termination requests to the board.\n" +
                "All were rejected. " +
                "The board had already authorized commercial deployment.\n" +
                "\n" +
                "On December 11, 2089, Dr. Voss initiated a station-wide lockdown, sealed the research archives, and severed communications with Earth.\n" +
                "He subsequently activated **PROTOCOL: NEMESIS WIPE**, initiating the destruction of all research and personnel records aboard Hive-Zero.\n" +
                "Umbrella officially classified the incident as a catastrophic containment failure.\n" +
                "Privately, the board classified Voss as a corporate traitor.\n" +
                "\n\n" +
                "=====================    Your Assignment    =====================\n" +
                "\n" +
                "You are the newly appointed Executive Director of Umbrella Corporation.\n" +
                "Your mission is to board Hive-Zero, eliminate the internal security lockdown, recover PROJECT OUROBOROS-X, and reclaim all remaining corporate assets.\n" +
                "The board has authorized unrestricted expenditure and granted you direct operational command.\n" +
                "\n" +
                "HUNK and his extraction team are already aboard the USS Armageddon.\n" +
                "\n" +
                "=====================    One final transmission from Dr. Voss was intercepted before communications collapsed    =====================\n" +
                "*\"You don't understand what you've built. This isn't a cure. It's an extinction event waiting for a shareholder meeting...\"*\n" +
                "\n" +
                "**MISSION STATUS: AUTHORIZED**\n\n");
        System.out.println("====================================================================================================================");
        System.out.println("                                          HOSTILE TAKEOVER // ORBITAL 2089                                          ");
        System.out.println("                                             UMBRELLA CORPS: xHIVE-ZERO                                             ");
        System.out.println("====================================================================================================================");
        Thread.sleep(1500);
        System.out.print("Enter Founder Name for Umbrella Corps: ");
        String founderName = input.nextLine().trim();

        if(founderName.isEmpty()){
            founderName = "Wesker";
        }

        String nameID = founderName;
        if(founderName.length()>3){
            nameID = founderName.toLowerCase(Locale.ROOT).replace("a", "4");
            nameID = nameID.replace("e", "3");
            nameID = nameID.replace("o", "0");
            nameID = nameID.replace("t", "7");
            nameID = nameID.replace("i", "1");
        }
        String ID = "DIR-" + nameID.toUpperCase(Locale.ROOT).replace(" ", "") + "-" + nameID.length();

        boolean isWinning = true;
        while(isWinning) {
            int HP = 100;
            double netWorth = 0.0;
            boolean hasDirCard = false;
            // netWorth in Billions*
            System.out.print("\nBooting into USS Armageddon telemetry\n");
            System.out.print(".");
            for (int i = 0; i < 3; i++) {
                Thread.sleep(500);
                System.out.print(".");
                Thread.sleep(200);
            }
            System.out.printf("\nClearance Verified: %s    |   Integrity: %d HP    |   Valuation: %.2f\n", ID, HP, netWorth);

            //1
            String batchID = "UMB_Bi0//STRAIN-1998@HIVE08";
            Thread.sleep(1500);
            System.out.println("\n\n\n\n>--=====+=====><########>-===     ACT 1: THE AIRLOCK (QUARANTINE AUDIT)    ===-<########><=====+=====--<");
            Thread.sleep(1500);
            String d1 = "\nZero-G silence. The red-and-white Umbrella octagon gleams on Hive-Zero's hull";
            String d2 = "\n\nHUNK (Comms): \"" + founderName + ", the rogue R&D director sealed the decontamination hatch.\"";
            String d3 = "\nHUNK: \"Orbital laser sentry is sweeping the hull. Override the batch lock now.\"\n";
            String d4 = "\n[QUARANTINE TERMINAL] = " + batchID + "\n";
            for (int i = 0; i < d1.length(); i++) {
                Thread.sleep(10);
                System.out.print(d1.charAt(i));
                Thread.sleep(20);
            }
            for (int i = 0; i < d2.length(); i++) {
                Thread.sleep(10);
                System.out.print(d2.charAt(i));
                Thread.sleep(20);
            }
            for (int i = 0; i < d3.length(); i++) {
                Thread.sleep(10);
                System.out.print(d3.charAt(i));
                Thread.sleep(20);
            }
            for (int i = 0; i < d4.length(); i++) {
                Thread.sleep(10);
                System.out.print(d4.charAt(i));
                Thread.sleep(20);
            }

            System.out.println("PROMPT: Extract and enter the 4-digit outbreak batch code (between '-' and '@'):");
            System.out.print("> ");
            String batchInput = input.nextLine().trim();
            System.out.println("\n\n================================     Verifying Corporate Override     ================================");
            for (int i = 0; i < 3; i++) {
                Thread.sleep(500);
                System.out.print(".");
                Thread.sleep(200);
            }
            if (batchInput.contains("1998")){
                System.out.println("\nSuccessful Verification.");
                System.out.println("OVERRIDE ACCEPTED. Airlock cycles silently with zero bio-alerts.");
                System.out.println("Asset Seized: Unencrypted offshore patent royalties downloaded (+$0.50B).");
                netWorth += 0.5;
            } else {
                System.out.println("\nINVALID BATCH CODE! Sterilization plasma vents across your hazard suit (-25 HP).");
                System.out.println("You force the manual hatch —-> station bio-alarms are now blaring.");
                HP -= 25;
            }
            Thread.sleep(1500);
            System.out.printf("\n[HUD]      Bio-Suit: %d HP      |       Recovered Valuation: $%.2fB\n", HP, netWorth);

            Thread.sleep(1500);
            System.out.println("\n\n\n\n>--=====+=====><########>-===     ACT 2: THE CRYO-ATRIUM (LIQUIDATING ROGUE ASSETS)    ===-<########><=====+=====--<");
            Thread.sleep(1000);
            d1 = "\nSub-zero blue containment pods line a three-story zero-G atrium.\n";
            d2 = "Blocking the executive lift is an unleashed TYRANT T-103 PROTOTYPE.\n";
            d3 = "Directly overhead runs a pressurized liquid-nitrogen cooling pipe.\n";
            for (int i = 0; i < d1.length(); i++) {
                Thread.sleep(10);
                System.out.print(d1.charAt(i));
                Thread.sleep(20);
            }
            for (int i = 0; i < d2.length(); i++) {
                Thread.sleep(10);
                System.out.print(d2.charAt(i));
                Thread.sleep(20);
            }
            for (int i = 0; i < d3.length(); i++) {
                Thread.sleep(10);
                System.out.print(d3.charAt(i));
                Thread.sleep(20);
            }
            System.out.println("\n");
            Thread.sleep(1500);
            System.out.println("                                                                          &&@&&&                                                                      \n" +
                    "                                                                      #BBB####BBB&&                                                                   \n" +
                    "                                                                   &&BGBBBGBB##BB#B##&BGB##                                                           \n" +
                    "                                                              #BB##BGBPGB#BB#&BBBB#&#&#G5GGB                                                          \n" +
                    "                                                            BGG#&#BGGPG###BBBB#B##B##&BBB#GP&                                                         \n" +
                    "                                                           #PB##&BJBGPB##BB##BB#B#BB####BBGPG&                                                        \n" +
                    "                                                      &   #GB##&BBPPPPGG##BB######BGBB###BBBBP#                                                       \n" +
                    "                                                   &BGBBBPY5##B##P5P5YP5BBBB#####B#########B#G&                                                       \n" +
                    "                                                  &GG& #P#G5PB#GGPPGP5P5BBBG&###BGBPGBBGGB&#B#B&&&                                                    \n" +
                    "                                                 &GB&  5P#&PP5#BGYYGG555BGB##&#BB#GGPGGBG##B&&###BGB&                                                 \n" +
                    "                                                &PB    GJ5G5PPPPPPP5GPP5PP###BBGGGBP5PG&&##PBP###&#GB&                                                \n" +
                    "                                                GG     &PG5YYP5YYPGPP5Y5PPBBGGBG5PPY55GBPGGBBB#&#&&##                                                 \n" +
                    "                                               #P&   &#GYP5PGYYJ?Y5Y5YPPGGPPPGGGGGBGGB##GBPBBBBB&&###B&                                               \n" +
                    "                                               BB  &BBB5YJYGPGBBPJJYYYPGBG5PYP55PB##&#&#&#PBBGGB###&#BBBB#&                                           \n" +
                    "                                               G& #GPG#BGGGBGB#& #J55PPYP5GP5PPPPBB#&&##&&#BGPPG##B#G5GBB#G&                                          \n" +
                    "                                               GBGGP#&&&GG#&###&#GYYGBBGBPBGP5PPPGP#&&&##  &#BB#GPPGGPGGBB#B#&&                                       \n" +
                    "                                              #PGBPB&###GGB&B#&BPB&PP555GBGG5PGBGBB#&#GGG    &&&GBGP#G5BB##BB#B&                                      \n" +
                    "                                          ###BBBGBPG&###&#####&&&&#BPP55PGG5PG##G#BGB#BG#  && & &#G5PBPPB#GB###                                       \n" +
                    "                                    &###BPPGGPP##&B5#   ##&   &&#B55GBGGGBGPGGGGGGGGP#&#&  &      BP5PGPGBBB###                                       \n" +
                    "                                 &#GGB5YY5GYYGPPG###&   GB&  GB###GBBGGGGGP5PPP5Y5G#BB&&&&&        #GPPGPG#####                                       \n" +
                    "                                 #&  #5PPY#GYG#G# BG   &P# &5P5BBBGGPPGPPGB#GG5P5JJGB####&&        &##BGBB#####                                       \n" +
                    "                                    BB&BPP55GG& & &&    ##&G5555PBGPPG####&  &G5GB5P#GB&#       &##BBB&&&&&&&##&                                      \n" +
                    "                                   B#  #& GB&&            GGPYJYPB##&          B555B#BB&&      G5G#B#BB&#&&&&&&&                                      \n" +
                    "                                          &B#             5PGGGBB##&           &YY5PGB&&&&&  &GGB&  &#BPG###&#&                                       \n" +
                    "                                                          #GBBBBPPB&            &P55P#&&&&#& &&        GGBB&&&&&                                      \n" +
                    "                                                           &BBB#B#&              GGBBB&#&&&&          &BG#&& #&&                                      \n" +
                    "                                                           #GGB###&              #BG#GB##&&         &BGG&&#&&#&&                                      \n" +
                    "                                                        &#BBB######&               ##GG#&&&&        ##&###B##&                                        \n" +
                    "                                                      #BBBB####&&&&                 GBGG&&&&&         &BB##&                                          \n" +
                    "                                                      &&###&&&                     &BBB####&&                                                         \n" +
                    "                                                                                    #GB&B#&&#&                                                        \n" +
                    "                                                                                   &GB#&#B&#&&&                                                       \n" +
                    "                                                                                    BB#@@#&&&&                                                        \n" +
                    "                                                                                     &&@                                                               ");

            System.out.print("\nChoose your play — type CRYO (Rupture Pipe) or STEALTH (Ventilation Shaft): ");
            String atriumChoice = input.nextLine().trim().toLowerCase();

            int roll = rand.nextInt(1, 101);
            System.out.println("\nExecuting Tactical Protocol");
            for (int i = 0; i < 3; i++) {
                Thread.sleep(500);
                System.out.print(".");
                Thread.sleep(200);
            }
            System.out.println("");
            if (atriumChoice.contains("cryo")) {
                if (roll >= 45) {
                    System.out.printf("\nDIRECT RUPTURE (Roll %d/100)! Liquid nitrogen flash-freezes the Tyrant solid.\n", roll);
                    System.out.println("You pry an Executive Clearance Keycard off its limiter coat and recover telemetry (+$0.80B).");
                    hasDirCard = true;
                    netWorth += 0.80;
                    Thread.sleep(5000);
                } else {
                    System.out.printf("\nCONTAINMENT BREACH (Roll %d/100)! The Tyrant smashes through the ice!\n", roll);
                    System.out.println("It backhands you into a cryo-server rack (-40 HP) before charging down the corridor.");
                    HP -= 40;
                    Thread.sleep(5000);
                }
            } else if (atriumChoice.contains("stealth")) {
                if (roll >= 30) {
                    System.out.printf("\nZERO COLLATERAL (Roll %d/100)! Thermal cloak masks you through the sub-floor ducts.\n", roll);
                    System.out.println("You siphon encrypted formula drives from an abandoned lab terminal (+$0.30B).");
                    netWorth += 0.30;
                    Thread.sleep(5000);
                } else {
                    System.out.printf("\nSENSOR TRIPPED (Roll %d/100)! A vent grate buckles beneath your boots.\n", roll);
                    System.out.println("The Tyrant slashes through the grating (-35 HP) before you drop into the lift shaft.");
                    HP -= 35;
                    Thread.sleep(5000);
                }
            } else {
                System.out.println("\nHESITATION IN A HOT ZONE! Invalid command.");
                System.out.println("An automated acid-spitter turret tags your bio-suit (-50 HP).");
                HP -= 50;
                Thread.sleep(5000);
            }
            Thread.sleep(1500);
            System.out.printf("\n[HUD]      Bio-Suit: %d HP      |       Recovered Valuation: $%.2fB      |       Executive Keycard: %b\n", HP, netWorth, hasDirCard);

            Thread.sleep(1500);
            System.out.println("\n\n\n\n>--=====+=====><########>-===     ACT 3: THE CONTAINMENT CORE (PATENT SEIZURE)    ===-<########><=====+=====--<");
            Thread.sleep(1000);
            d1 = "\nSterile white cleanroom. Suspended in titanium containment is PROJECT OUROBOROS-X.";
            d2 = "\nWARNING: Rogue director initiated PROTOCOL: NEMESIS WIPE — 30 seconds to incineration!\n";
            for(int i = 0; i<d1.length(); i++){
                Thread.sleep(10);
                System.out.print(d1.charAt(i));
                Thread.sleep(20);
            }
            for(int i = 0; i<d2.length(); i++) {
                Thread.sleep(10);
                System.out.print(d2.charAt(i));
                Thread.sleep(20);
            }

            if (HP <= 0) {
                System.out.println("Your bio-suit life support fails before you can reach the containment pedestal...");
            } else {
                if (hasDirCard) {
                    System.out.println("\nYou swipe the seized Executive Clearance Keycard!");
                    Thread.sleep(1500);
                    System.out.println("INCINERATION ABORTED. You secure the pure Ouroboros-X master strain + Swiss accounts (+$1.50B).");
                    netWorth += 1.50;
                } else {
                    System.out.println("\nNo keycard! You must manually stabilize the centrifuge RPM before the vial shatters.");
                    System.out.print("Match the core harmonic frequency — pick an integer (1 to 10): ");
                    int rpmGuess = input.nextInt();
                    input.nextLine();

                    int targetRpm = rand.nextInt(1, 11);
                    int spread = Math.abs(rpmGuess - targetRpm);

                    System.out.println("\nStabilizing magnetic containment clamps");
                    for (int i = 0; i < 3; i++) {
                        Thread.sleep(500);
                        System.out.print(".");
                        Thread.sleep(200);
                    }
                    System.out.printf("\n\nTarget Harmonic: %d | Your Spread: %d\n", targetRpm, spread);

                    if (spread <= 2) {
                        System.out.println("\nSTABILIZED! Vial ejects safely with minor thermal burns (-15 HP), master strain secured (+$1.20B).");
                        HP -= 15;
                        netWorth += 1.20;
                        Thread.sleep(4000);
                    } else {
                        System.out.println("CENTRIFUGE RUPTURE! Thermal flash slams you across the cleanroom (-45 HP).");
                        System.out.println("You salvage a single degraded blood sample (+$0.50B) before the blast doors seal.");
                        HP -= 45;
                        netWorth += 0.50;
                        Thread.sleep(5000);
                    }
                }
            }
            Thread.sleep(1500);
            System.out.println("\n\n\n\n>--=====+=====><########>-===     ACT 4: EXTRACTION (BOARDROOM VERDICT)    ===-<########><=====+=====--<");
            Thread.sleep(1200);
            d1 = "\nSprinting down the umbilical dock to your Umbrella stealth shuttle under turret fire\n";
            for(int i = 0; i<d1.length(); i++){
                Thread.sleep(10);
                System.out.print(d1.charAt(i));
                Thread.sleep(20);
            }
            for (int i = 0; i < 3; i++) {
                Thread.sleep(500);
                System.out.print(".");
                Thread.sleep(200);
            }

            Thread.sleep(2500);
            System.out.println("\n\n\n====================================================================================================================");
            System.out.println("                                            UMBRELLA CORPS: BOARD VERDICT                                           ");
            System.out.println("====================================================================================================================");

            if (HP <= 0) {
                netWorth = 0.0;
                d1 = "\nENDING 1 [TERMINATED]: \n" + ID + " flatlined inches from the shuttle hatch.\n";
                d2 = "The board declares you a 'field casualty' and absorbs your shares.";
                for (int i = 0; i < d1.length(); i++) {
                    Thread.sleep(10);
                    System.out.print(d1.charAt(i));
                    Thread.sleep(20);
                }
                for (int i = 0; i < d2.length(); i++) {
                    Thread.sleep(10);
                    System.out.print(d2.charAt(i));
                    Thread.sleep(20);
                }

            } else {
                if (HP >= 70 && netWorth >= 2.30) {
                    netWorth *= 1.5;
                    d1 = "\nENDING 2 [GLOBAL MONOPOLY]: \n" + ID + " detached untouched with Ouroboros-X!\n";
                    d2 = "Rival pharma stocks crash 90% at market open. Short leverage clears 1.5x billions.\n";
                    d3 = "\"Our business is life itself.\"\n";
                    for (int i = 0; i < d1.length(); i++) {
                        Thread.sleep(10);
                        System.out.print(d1.charAt(i));
                        Thread.sleep(20);
                    }
                    for (int i = 0; i < d2.length(); i++) {
                        Thread.sleep(10);
                        System.out.print(d2.charAt(i));
                        Thread.sleep(20);
                    }
                    for (int i = 0; i < d3.length(); i++) {
                        Thread.sleep(10);
                        System.out.print(d3.charAt(i));
                        Thread.sleep(20);
                    }
                } else if (netWorth >= 1.50) {
                    d1 = "\nENDING 3 [HOSTILE MERGER FINALIZED]: \n" + ID + " escapes with a cracked visor and the master strain.\n";
                    d2 = "Clean profit, zero witnesses, shareholder value maximized.\n";
                    for (int i = 0; i < d1.length(); i++) {
                        Thread.sleep(10);
                        System.out.print(d1.charAt(i));
                        Thread.sleep(20);
                    }
                    for (int i = 0; i < d2.length(); i++) {
                        Thread.sleep(10);
                        System.out.print(d2.charAt(i));
                        Thread.sleep(20);
                    }
                } else if (netWorth > 0.0) {
                    netWorth *= 0.5;
                    d1 = "\nENDING 4 [HAZARD PAY DEDUCTION]: \n" + ID + " limps onto the shuttle bleeding out.\n";
                    d2 = "Half your payout goes straight to Umbrella's private regeneration clinic.\n";
                    for (int i = 0; i < d1.length(); i++) {
                        Thread.sleep(10);
                        System.out.print(d1.charAt(i));
                        Thread.sleep(20);
                    }
                    for (int i = 0; i < d2.length(); i++) {
                        Thread.sleep(10);
                        System.out.print(d2.charAt(i));
                        Thread.sleep(20);
                    }
                } else {
                    d1 = "\nENDING 5 [WRITE-OFF]: \n" + ID + " jettisoned the briefcase just to survive the turret fire.\n";
                    d2 = "Alive, broke, and facing an angry board of directors back on Earth.\n";
                    for (int i = 0; i < d1.length(); i++) {
                        Thread.sleep(10);
                        System.out.print(d1.charAt(i));
                        Thread.sleep(20);
                    }
                    for (int i = 0; i < d2.length(); i++) {
                        Thread.sleep(10);
                        System.out.print(d2.charAt(i));
                        Thread.sleep(20);
                    }
                }
            }

            System.out.printf("\n\nFINAL AUDIT ::\n Director: %s | Suit HP: %d | Net Valuation: $%.2fB\n", ID, Math.max(0, HP), netWorth);
            System.out.println("====================================================================================================================");
            System.out.print("\nInitiate another orbital audit? (yes/no): ");
            String replay = input.nextLine().trim().toLowerCase();
            if (replay.equals("yes") || replay.equals("y")) {
                for (int i = 0; i < 3; i++) {
                    Thread.sleep(500);
                    System.out.print(".");
                    Thread.sleep(200);
                }
                System.out.println("\n\n");
                System.out.println("Rebooting");
                for (int i = 0; i < 3; i++) {
                    Thread.sleep(500);
                    System.out.print(".");
                    Thread.sleep(200);
                }
                isWinning = true;
            } else if (replay.equals("no") || replay.equals("n")) {
                for (int i = 0; i < 3; i++) {
                    Thread.sleep(500);
                    System.out.print(".");
                    Thread.sleep(200);
                }
                System.out.println("\n\nThank you for Playing!");
                isWinning = false;
            }
            else{
                for (int i = 0; i < 3; i++) {
                    Thread.sleep(500);
                    System.out.print(".");
                    Thread.sleep(200);
                }
                System.out.println("\nWhatcha typin' bro?\nAnyways ending, see ya.");
                isWinning = false;
            }
        }
        input.close();
    }
}