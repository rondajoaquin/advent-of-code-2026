(ns day-3)

; For example, each of these small maps contains one square:
; 
; #...#
; .....
; .....
; .....
; #...#
;
; .#..#
; .....
; .....
; .#..#
; .....
;
; .....
; .....
; .##..
; .##..
; .....
;
; #.###
; .##.#
; ##.##
; .#.#.
; .##.#
;
; These maps each contain two squares:
; 
; #..#
; .##.
; .##.
; #..#
;
; #...#
; .....
; ..#.#
; .....
; #.#.#
;
; #...#..
; .......
; ..#...#
; .......
; #...#..
; .......
; ..#...#
;
; .##..
; .##.#
; .....
; #.##.
; ..##.
;
; This map contains 5 squares (four small and one large):
; 
; #.#.#
; .....
; #.#.#
; .....
; #.#.#
;
; This map contains 30 squares:
; 
; #####
; #####
; #####
; #####
; #####

(def corner \#)

(def input1 '("#.#.#"
              "....."
              "#.#.#"
              "....."
              "#.#.#"))

(def input2 '("#####"
              "#####"
              "#####"
              "#####"
              "#####"))

(defn load_file [file_name]
      (clojure.string/split-lines
       (slurp file_name)))

(def input_file (load_file "input.txt"))

(def field
     (apply str input_file))

(def size
     (Math/sqrt (count field)))

(defn check_corner [pos]
      (= (get field pos) corner))

(defn get_x_cord [position]
      (mod position size))

(defn get_y_cord [position]
      (quot position size))

(defn get_cords [position]
      {:x (get_x_cord position) :y (get_y_cord position)})

(defn get_position [x y]
      (+ (* y size) x))

(defn find_diagonal_cords [x y]
      (let [init_x (dec x) init_y (dec y)]
           (loop [sub_x init_x sub_y init_y points []]
                 (if (and (<= 0 sub_x) (<= 0 sub_y))
                     (recur (dec sub_x) (dec sub_y) (conj points {:x sub_x :y sub_y}))
                     points))))

(defn find_top_right [top_left bottom_right]
      (let [top_left_x (:x top_left) top_left_y (:y top_left) bottom_right_x (:x bottom_right) bottom_right_y (:y bottom_right)]
           {:x bottom_right_x :y top_left_y}))

(defn find_bottom_left [top_left bottom_right]
      (let [top_left_x (:x top_left) top_left_y (:y top_left) bottom_right_x (:x bottom_right) bottom_right_y (:y bottom_right)]
           {:x top_left_x :y bottom_right_y}))

(defn find_squares [x y]
      (let [diagonals (find_diagonal_cords x y)]
           (loop [n diagonals total 0]
                 (if-let [c (first n)]
                         (let [corners (conj [] c (find_top_right c {:x x :y y}) (find_bottom_left c {:x x :y y}))]
                              (let [all_valid (every? true? (map (fn [arg] (check_corner (get_position (:x arg) (:y arg)))) corners))]
                                   (recur (rest n) (if all_valid (inc total) total))))
                         total))))

(defn part_one [opts]
      (loop [pos 0 total 0]
            (if (<= pos (- (count field) 1))
                (do
                 (let [cords (get_cords pos)]
                      (println "Position: " (str pos) (find_squares (:x cords) (:y cords)))
                      (recur (inc pos) (+ total (if (check_corner pos) (find_squares (:x cords) (:y cords)) 0)))))
                (println "Total:" total))))
