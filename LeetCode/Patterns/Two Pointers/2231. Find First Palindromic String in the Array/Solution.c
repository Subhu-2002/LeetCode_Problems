int isPalindromic(char *word) {
    int left = 0;
    int right = strlen(word) - 1;

    while(left < right) {
        if(word[left] != word[right])
            return 0;

        left++;
        right--;
    }

    return 1;
}

char* firstPalindrome(char** words, int wordsSize) {
    int i;
    for(i=0; i<wordsSize; i++) {
        if(isPalindromic(words[i]))
            return words[i];
    }

    return "";
}
