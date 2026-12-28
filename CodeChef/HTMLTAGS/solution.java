        // Minimum valid tag is "</x>" (length 4)
        if (tag.length() < 4) {
            return false;
        }
        
        // Must start with "</" and end with ">"
        if (!tag.startsWith("</") || !tag.endsWith(">")) {
            return false;
        }
        
        // Check every character in the body (from index 2 to length - 2)
        for (int i = 2; i < tag.length() - 1; i++) {
            char ch = tag.charAt(i);
            boolean isLowerCase = (ch >= 'a' && ch <= 'z');
            boolean isDigit = (ch >= '0' && ch <= '9');
            
            if (!isLowerCase && !isDigit) {
                return false;
            }
        }
        
        return true;
    }
}
