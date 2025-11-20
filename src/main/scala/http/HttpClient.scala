package http

trait HttpClient {
    def get(url: String, headers: Map[String, String] = Map.empty): String
}
