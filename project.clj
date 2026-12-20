(defproject cryogen "0.1.0"
            :description "Simple static site generator"
            :url "https://github.com/lacarmen/cryogen"
            :license {:name "Eclipse Public License"
                      :url "http://www.eclipse.org/legal/epl-v10.html"}
            :dependencies [[org.clojure/clojure "1.12.8"]
                           [ring/ring-devel "1.15.6"]
                           [compojure "1.8.0"]
                           [ring-server "0.5.0"]
                           [cryogen-flexmark "0.1.5"]
                           [cryogen-core "0.5.2"]]
            :plugins [[lein-ring "0.12.6"]]
            :managed-dependencies [[org.bouncycastle/bcpkix-jdk18on "1.81.1"]
                                   [org.bouncycastle/bcutil-jdk18on "1.81.1"]
                                   [org.bouncycastle/bcprov-jdk18on "1.81.1"]
                                   [commons-io/commons-io "2.18.0"]]
            :main cryogen.core
            :ring {:init cryogen.server/init
                   :handler cryogen.server/handler})
