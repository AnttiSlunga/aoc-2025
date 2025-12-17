(ns aoc-2025.puzzles.day3
  (:require [aoc-2025.core :as core]
            [clojure.string :as str]))

(defn part1 []
  (->> (core/get-map-like-input "day3")
       (mapv (fn [r] (let [biggest (first (sort > (drop-last r)))
                           big-log (str/index-of (apply str r) (str biggest))
                           rest-ff (drop (inc big-log) r)
                           second (first (sort > rest-ff))]
                       (Long/parseLong (str biggest second)))))
       (apply +)))
