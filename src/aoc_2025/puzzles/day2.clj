(ns aoc-2025.puzzles.day2
  (:require [aoc-2025.core :as core]
            [clojure.string :as str]))

(defn find-match [value]
  (when (even? (count value))
    (let [obj (apply str (first (split-at (quot (count value) 2) value)))
          matcher (re-matcher (re-pattern obj) value)]
      (when (.find matcher)
        (when (.find matcher)
          value)))))

(defn possible-sequences [value]
  (let [half-size (quot (count value) 2)
        max-size (count value)]
    (loop
      [size 1
       vals []]
      (if (>= size max-size)
        (filter #(<= (count %) half-size) vals)
        (recur
          (inc size)
          (conj vals (subs value 0 size)))))))

(defn find-all-match [value]
  (let [sequt (possible-sequences value)]
    (loop
      [possible-sequences sequt
       match nil]
      (if (or (some? match) (empty? possible-sequences))
        match
        (let [matches (re-seq (re-pattern (first possible-sequences)) value)
              needed-match (count (partition (count (first possible-sequences)) value))
              needed-match (if (< (* needed-match (count (first possible-sequences))) (count value)) (inc needed-match) needed-match)]
          (recur
            (rest possible-sequences)
            (when (= (count matches) needed-match)
              value)))))))

(defn checkids [range part]
  (let [start (Long/parseLong (first (str/split range #"-")))
        end (Long/parseLong (second (str/split range #"-")))]
    (loop
      [i start
       invalid []]
      (if (> i end)
        (remove nil? invalid)
        (recur (inc i) (conj invalid (if (= 1 part) (find-match (str i)) (find-all-match (str i)))))))))

(defn part1 []
  (let [ranges (str/split (first (core/get-input "day2")) #",")]
    (->> (loop
           [ranges ranges
            result []]
           (if (empty? ranges)
             (remove empty? result)
             (recur (rest ranges) (conj result (checkids (first ranges) 1)))))
         flatten
         (map #(Long/parseLong %))
         (apply +))))

;;45814076230
(defn part2 []
  (let [ranges (str/split (first (core/get-input "day2")) #",")]
    (->> (loop
           [ranges ranges
            result []]
           (if (empty? ranges)
             (remove empty? result)
             (recur (rest ranges) (conj result (checkids (first ranges) 2)))))
         flatten
         (map #(Long/parseLong %))
         (apply +))))