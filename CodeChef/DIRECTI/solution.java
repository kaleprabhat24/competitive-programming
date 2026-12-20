                for (int i = 0; i < n; i++) {
                    String line = sc.nextLine();
                    int onIndex = line.indexOf(" on ");
                    turns[i] = line.substring(0, onIndex);      // "Begin", "Left", or 
                        "Right"
                    roads[i] = line.substring(onIndex + 4);     // Road name after " on "
                }
                
                // The reversed route always starts on the last road
                System.out.println("Begin on " + roads[n - 1]);
                
                // For the remaining roads, take the opposite of the turn that led into the 
                    next road
                for (int i = n - 2; i >= 0; i--) {
                    String newTurn = turns[i + 1].equals("Left") ? "Right" : "Left";
                    System.out.println(newTurn + " on " + roads[i]);
                }
                
                // Print a blank line after each test case
                System.out.println();
            }
        }
        sc.close();
    }
}
