class ApiConfig {
  /// URL de base de l'API.
  ///
  /// Par défaut, l'API de production hébergée par NTech-Consulting. Pour
  /// travailler contre un serveur local, surcharger au lancement plutôt que
  /// modifier ce fichier :
  ///
  ///   flutter run --dart-define=API_BASE_URL=http://10.0.2.2:8000/api   (émulateur Android)
  ///   flutter run --dart-define=API_BASE_URL=http://localhost:8000/api  (simulateur iOS)
  ///   flutter run --dart-define=API_BASE_URL=http://192.168.1.XX:8000/api (appareil physique)
  static const String baseUrl = String.fromEnvironment(
    'API_BASE_URL',
    defaultValue: 'https://money-monitoring.ntechconsultingmg.tech/api',
  );

  static const String register = '$baseUrl/register';
  static const String login = '$baseUrl/login';
  static const String logout = '$baseUrl/logout';
  static const String user = '$baseUrl/user';
  static const String transactions = '$baseUrl/transactions';
  static const String startups = '$baseUrl/startups';
  static const String categories = '$baseUrl/categories';
  static const String dashboardKpis = '$baseUrl/dashboard/kpis';
  static const String dashboardCharts = '$baseUrl/dashboard/charts';
  static const String exportPdf = '$baseUrl/export/pdf';
  static const String exportExcel = '$baseUrl/export/excel';
  static const String notificationConfig = '$baseUrl/notifications/config';
}