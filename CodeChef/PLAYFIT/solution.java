                    st = new StringTokenizer(br.readLine());
                }
                int currentGoals = Integer.parseInt(st.nextToken());
                
                // Update minimum goals seen so far
                if (currentGoals < minGoals) {
                    minGoals = currentGoals;
                } 
                // Otherwise, check if the improvement beats our best difference
                else if (currentGoals - minGoals > maxDiff) {
                    maxDiff = currentGoals - minGoals;
                }
            }
            
            if (maxDiff > 0) {
                out.append(maxDiff).append("\n");
            } else {
                out.append("UNFIT\n");
            }
        }
        
        System.out.print(out.toString());
    }
}
