(ns aoc-2025.puzzles.day1
  (:require [aoc-2025.core :as core]))

(defn turn-left [current steps zeros]
  (if (zero? steps)
    [(if (= 100 current) 0 current) zeros]
    (recur (if (pos? (dec current)) (dec current) 100) (dec steps) (if (zero? (dec current)) (inc zeros) zeros))))

(defn turn-right [current steps zeros]
  (if (zero? steps)
    [(if (= 100 current) 0 current) zeros]
    (recur (if (= 100 (inc current)) 0 (inc current)) (dec steps) (if (= 100 (inc current)) (inc zeros) zeros))))

(defn part1 []
  (let [codes (->> (core/get-input "day1")
                   (mapv (fn [v] [(str (first v)) (Integer/parseInt (apply str (rest v)))])))]
    (loop [codes codes
           position 50
           zeros 0]
      (if (empty? codes)
        zeros
        (let [code (first codes)
              [new-pos new-zeros] (if (= "L" (first code)) (turn-left (if (zero? position) 100 position) (second code) 0) (turn-right position (second code) 0))
              _ (println " The dial is rotated " code " to point at " new-pos " zeros " new-zeros)]
          (recur (rest codes) new-pos (+ zeros new-zeros)))))))