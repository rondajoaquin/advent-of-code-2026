(ns day-1)

;(def ids '(57 57 55 57 76 78 57 45 43 78 43 76 43 78 57 45 57 76 43 43 76))
(def file_name "input.txt")

(defn parse-int [s]
      (Integer. (re-find #"[0-9]*" s)))

(defn load_file []
      (map parse-int
           (clojure.string/split-lines
            (slurp file_name))))

(def ids (load_file))

(defn test1 [opts]
      (println
       (let [results (frequencies ids)]
            (take 3 (keys (sort-by val > results))))))

(defn part_one [opts]
      (println
       (let [results (frequencies ids)]
            (apply *
                   (take 3 (keys (sort-by val > results)))))))

(defn test2 [opts]
      (println
       (let [results (frequencies ids)]
            (take 3 (keys (sort-by val < results))))))

(defn part_two [opts]
      (println
       (let [results (frequencies ids)]
            (apply *
                   (take 3 (keys (sort-by val < results)))))))
