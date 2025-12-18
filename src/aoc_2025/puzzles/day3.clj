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
       ;(apply +)
       ))

;;169685670469164
(defn part2 []
  (->> (core/get-map-like-input "day3")
       (mapv (fn [r]
               (loop [idx 12
                      row r
                      result []]
                 (if (= idx 0)
                   result
                   (let [biggest (first (sort > (drop-last (dec idx) row)))
                         big-log (str/index-of (apply str row) (str biggest))
                         rest-row (drop (inc big-log) row)]
                     (recur (dec idx) rest-row (conj result biggest)))))))
       (mapv #(apply str %))
       (mapv #(Long/parseLong %))
       (apply +)))
