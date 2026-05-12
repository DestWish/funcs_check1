(def lo (atom 0))
(def hi (atom 100))

(defn guess-my-number []
    (println (quot (+ @hi @lo) 2))
)

(defn start [reqmin reqmax]
    (reset! lo reqmin)
    (reset! hi reqmax)
    (guess-my-number)
)

(defn smaller []
    (reset! hi (quot (+ @hi @lo) 2))
    (guess-my-number)
)

(defn bigger []
    (reset! lo (quot (+ @hi @lo) 2))
    (guess-my-number)
)

(defn main []
    (let [answer (read-line) parts (clojure.string/split answer #" ")]
    (cond 
        (= (first parts) "start") (start (Integer/parseInt (nth parts 1)) (Integer/parseInt (nth parts 2)))
        (= answer "smaller") (smaller)
        (= answer "bigger")  (bigger)
        :else (println "Bad request")
    ))
    (main))

(main)