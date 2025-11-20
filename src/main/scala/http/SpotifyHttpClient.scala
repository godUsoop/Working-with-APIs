package http

case class SpotifyHttpClient(token: String) extends HttpClient {
    override def get(url: String, headers: Map[String, String]): String = {
        val res = requests.get(url, headers = headers + ("Authorization" -> s"Bearer $token"))
        res.text()
    }
}