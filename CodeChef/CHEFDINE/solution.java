            }
            
            // If distinct categories are fewer than K, it's impossible
            if (minTimePerCategory.size() < K) {
                out.append(-1).append("\n");
                continue;
            }
            
            // Sort the minimum cooking times of all distinct categories
            List<Integer> minTimes = new ArrayList<>(minTimePerCategory.values());
            Collections.sort(minTimes);
            
            // Sum the K smallest cooking times using long to avoid overflow
            long totalTime = 0;
            for (int i = 0; i < K; i++) {
                totalTime += minTimes.get(i);
            }
            
            out.append(totalTime).append("\n");
        }
        
        System.out.print(out.toString());
    }
}
