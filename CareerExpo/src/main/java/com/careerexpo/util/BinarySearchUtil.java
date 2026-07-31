package com.careerexpo.util;

import com.careerexpo.model.Candidate;

import java.util.List;

/**
 * Binary search helper used to look up a candidate by token number in
 * O(log n) once the working list has been sorted by token number.
 * Demonstrates the "Basic DSA" requirement alongside the Collections
 * Framework (ArrayList/List) already used throughout the DAO layer.
 */
public final class BinarySearchUtil {

    private BinarySearchUtil() {
        // utility class
    }

    /**
     * @param candidates list SORTED ASCENDING by token number
     * @param tokenNumber the token to find
     * @return the matching Candidate, or null if not found
     */
    public static Candidate findByToken(List<Candidate> candidates, int tokenNumber) {
        int low = 0;
        int high = candidates.size() - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            int midToken = candidates.get(mid).getTokenNumber();

            if (midToken == tokenNumber) {
                return candidates.get(mid);
            } else if (midToken < tokenNumber) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return null;
    }
}
