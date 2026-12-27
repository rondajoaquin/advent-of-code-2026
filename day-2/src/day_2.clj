(ns day-2)

;The waypoints appear in a repeating pattern of six colors: red (r), orange (o), yellow (y), green (g), blue (b), and violet (v). 
;The robot starts at a red waypoint. So, the first few waypoints look like this:
;roygbvroygbvroygbvroygbvroygbvroygbvroygbvroygbv...

;A robot with program roygbv would travel a total distance of 11.
;A robot with program vbgyor would travel a total distance of 30.
;A robot with program vvvvvv would travel a total distance of 35.

(def file_name "input.txt")
(def waypoints '(\r \o \y \g \b \v))
(def path (cycle waypoints))
(def input1 "roygbv")
(def input2 "vbgyor")
(def input3 "vvvvvv")

(defn load_file []
 ; Clean \n char
      (clojure.string/trim (slurp file_name)))

(def input_file (load_file))

(defn part_one [opts]
      (let [path_index (rest path)]
           (loop [xs input_file pt path_index total 0]
                 (if-let [c (first xs)]
                         (let [position (inc (.indexOf pt c))]
                              (recur (rest xs) (drop position pt) (+ total position)))
                         (println total)))))

(defn test6 [opt]
      (let [freq (frequencies input_file)]

           ; r --> v
           ; v --> b
           ; b --> g
           ; g --> y
           ; y --> o
           ; o --> r

           (let [r (get freq \r 0) o (get freq \o 0) y (get freq \y 0) g (get freq \g 0) b (get freq \b 0) v (get freq \v 0)]
                (str
                 (apply str (repeat r \r))
                 (apply str (repeat v \v))
                 (apply str (repeat b \b))
                 (apply str (repeat g \g))
                 (apply str (repeat y \y))
                 (apply str (repeat o \o))))))

(defn part_two [opts]
      (let [path_index (rest path)]
           (loop [xs (test6 nil) pt path_index total 0]
                 (if-let [c (first xs)]
                         (let [position (inc (.indexOf pt c))]
                              (recur (rest xs) (drop position pt) (+ total position)))
                         (println total)))))
