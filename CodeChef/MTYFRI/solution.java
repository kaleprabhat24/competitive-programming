                }
            }

            // Sort Motu's elements descending (largest first)
            // Sort Tomu's elements ascending (smallest first)
            motu.sort(Collections.reverseOrder());
            Collections.sort(tomu);

            int swaps = Math.min(K, Math.min(motu.size(), tomu.size()));
            for (int i = 0; i < swaps; i++) {
                int evenVal = motu.get(i);
                int oddVal = tomu.get(i);
                if (evenVal > oddVal) {
                    motuSum = motuSum - evenVal + oddVal;
                    tomuSum = tomuSum - oddVal + evenVal;
                } else {
                    break;
                }
            }

            System.out.println(tomuSum > motuSum ? "YES" : "NO");
        }
    }
}
