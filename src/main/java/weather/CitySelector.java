package weather;

import java.util.ArrayList;
import java.util.List;

public class CitySelector {

    public record City(String name, String display) {}
    public record Country(String name, List<City> cities) {}

    private static final List<Country> COUNTRIES = buildCountries();

    private static List<Country> buildCountries() {
        return List.of(
            new Country("Argentina", List.of(
                new City("Buenos Aires", "Buenos Aires"),
                new City("Cordoba", "Cordoba"),
                new City("Rosario", "Rosario"),
                new City("Mendoza", "Mendoza")
            )),
            new Country("Australia", List.of(
                new City("Sydney", "Sydney"),
                new City("Melbourne", "Melbourne"),
                new City("Brisbane", "Brisbane"),
                new City("Perth", "Perth"),
                new City("Adelaide", "Adelaide"),
                new City("Gold Coast", "Gold Coast"),
                new City("Canberra", "Canberra")
            )),
            new Country("Austria", List.of(
                new City("Vienna", "Vienna"),
                new City("Graz", "Graz"),
                new City("Linz", "Linz")
            )),
            new Country("Bangladesh", List.of(
                new City("Dhaka", "Dhaka"),
                new City("Chittagong", "Chittagong"),
                new City("Khulna", "Khulna")
            )),
            new Country("Belgium", List.of(
                new City("Brussels", "Brussels"),
                new City("Antwerp", "Antwerp"),
                new City("Ghent", "Ghent")
            )),
            new Country("Bolivia", List.of(
                new City("La Paz", "La Paz"),
                new City("Santa Cruz", "Santa Cruz")
            )),
            new Country("Brazil", List.of(
                new City("Sao Paulo", "Sao Paulo, Brazil"),
                new City("Rio de Janeiro", "Rio de Janeiro"),
                new City("Brasilia", "Brasilia"),
                new City("Salvador", "Salvador"),
                new City("Fortaleza", "Fortaleza"),
                new City("Belo Horizonte", "Belo Horizonte"),
                new City("Manaus", "Manaus"),
                new City("Curitiba", "Curitiba"),
                new City("Recife", "Recife"),
                new City("Porto Alegre", "Porto Alegre")
            )),
            new Country("Cambodia", List.of(
                new City("Phnom Penh", "Phnom Penh"),
                new City("Siem Reap", "Siem Reap")
            )),
            new Country("Canada", List.of(
                new City("Toronto", "Toronto, ON"),
                new City("Montreal", "Montreal, QC"),
                new City("Vancouver", "Vancouver, BC"),
                new City("Calgary", "Calgary, AB"),
                new City("Edmonton", "Edmonton, AB"),
                new City("Ottawa", "Ottawa, ON"),
                new City("Winnipeg", "Winnipeg, MB"),
                new City("Quebec City", "Quebec City, QC")
            )),
            new Country("Chile", List.of(
                new City("Santiago", "Santiago"),
                new City("Valparaiso", "Valparaiso"),
                new City("Concepcion", "Concepcion")
            )),
            new Country("China", List.of(
                new City("Shanghai", "Shanghai"),
                new City("Beijing", "Beijing"),
                new City("Guangzhou", "Guangzhou"),
                new City("Shenzhen", "Shenzhen"),
                new City("Chengdu", "Chengdu"),
                new City("Nanjing", "Nanjing"),
                new City("Wuhan", "Wuhan"),
                new City("Xi'an", "Xi'an"),
                new City("Hangzhou", "Hangzhou"),
                new City("Hong Kong", "Hong Kong"),
                new City("Tianjin", "Tianjin"),
                new City("Chongqing", "Chongqing"),
                new City("Shenyang", "Shenyang"),
                new City("Dongguan", "Dongguan")
            )),
            new Country("Colombia", List.of(
                new City("Bogota", "Bogota"),
                new City("Medellin", "Medellin"),
                new City("Cali", "Cali"),
                new City("Barranquilla", "Barranquilla"),
                new City("Cartagena", "Cartagena")
            )),
            new Country("Costa Rica", List.of(
                new City("San Jose", "San Jose, Costa Rica")
            )),
            new Country("Cuba", List.of(
                new City("Havana", "Havana")
            )),
            new Country("Czech Republic", List.of(
                new City("Prague", "Prague"),
                new City("Brno", "Brno")
            )),
            new Country("Denmark", List.of(
                new City("Copenhagen", "Copenhagen"),
                new City("Aarhus", "Aarhus")
            )),
            new Country("Dominican Republic", List.of(
                new City("Santo Domingo", "Santo Domingo")
            )),
            new Country("Ecuador", List.of(
                new City("Quito", "Quito"),
                new City("Guayaquil", "Guayaquil")
            )),
            new Country("Egypt", List.of(
                new City("Cairo", "Cairo"),
                new City("Alexandria", "Alexandria"),
                new City("Giza", "Giza"),
                new City("Luxor", "Luxor")
            )),
            new Country("Ethiopia", List.of(
                new City("Addis Ababa", "Addis Ababa"),
                new City("Dire Dawa", "Dire Dawa")
            )),
            new Country("Finland", List.of(
                new City("Helsinki", "Helsinki"),
                new City("Espoo", "Espoo")
            )),
            new Country("France", List.of(
                new City("Paris", "Paris"),
                new City("Marseille", "Marseille"),
                new City("Lyon", "Lyon"),
                new City("Toulouse", "Toulouse"),
                new City("Nice", "Nice"),
                new City("Nantes", "Nantes"),
                new City("Strasbourg", "Strasbourg"),
                new City("Montpellier", "Montpellier")
            )),
            new Country("Germany", List.of(
                new City("Berlin", "Berlin"),
                new City("Hamburg", "Hamburg"),
                new City("Munich", "Munich"),
                new City("Cologne", "Cologne"),
                new City("Frankfurt", "Frankfurt"),
                new City("Stuttgart", "Stuttgart"),
                new City("Dusseldorf", "Dusseldorf"),
                new City("Leipzig", "Leipzig"),
                new City("Dortmund", "Dortmund"),
                new City("Essen", "Essen")
            )),
            new Country("Ghana", List.of(
                new City("Accra", "Accra"),
                new City("Kumasi", "Kumasi")
            )),
            new Country("Greece", List.of(
                new City("Athens", "Athens"),
                new City("Thessaloniki", "Thessaloniki")
            )),
            new Country("Guatemala", List.of(
                new City("Guatemala City", "Guatemala City")
            )),
            new Country("Hungary", List.of(
                new City("Budapest", "Budapest"),
                new City("Debrecen", "Debrecen")
            )),
            new Country("India", List.of(
                new City("Mumbai", "Mumbai"),
                new City("Delhi", "Delhi"),
                new City("Bangalore", "Bangalore"),
                new City("Hyderabad", "Hyderabad"),
                new City("Chennai", "Chennai"),
                new City("Kolkata", "Kolkata"),
                new City("Pune", "Pune"),
                new City("Ahmedabad", "Ahmedabad"),
                new City("Jaipur", "Jaipur"),
                new City("Lucknow", "Lucknow"),
                new City("Surat", "Surat")
            )),
            new Country("Indonesia", List.of(
                new City("Jakarta", "Jakarta"),
                new City("Surabaya", "Surabaya"),
                new City("Bandung", "Bandung"),
                new City("Medan", "Medan"),
                new City("Denpasar", "Denpasar, Bali")
            )),
            new Country("Iran", List.of(
                new City("Tehran", "Tehran"),
                new City("Mashhad", "Mashhad"),
                new City("Isfahan", "Isfahan"),
                new City("Shiraz", "Shiraz")
            )),
            new Country("Iraq", List.of(
                new City("Baghdad", "Baghdad"),
                new City("Basra", "Basra")
            )),
            new Country("Ireland", List.of(
                new City("Dublin", "Dublin"),
                new City("Cork", "Cork")
            )),
            new Country("Israel", List.of(
                new City("Tel Aviv", "Tel Aviv"),
                new City("Jerusalem", "Jerusalem"),
                new City("Haifa", "Haifa")
            )),
            new Country("Italy", List.of(
                new City("Rome", "Rome"),
                new City("Milan", "Milan"),
                new City("Naples", "Naples"),
                new City("Turin", "Turin"),
                new City("Palermo", "Palermo"),
                new City("Genoa", "Genoa"),
                new City("Florence", "Florence"),
                new City("Bologna", "Bologna"),
                new City("Venice", "Venice")
            )),
            new Country("Japan", List.of(
                new City("Tokyo", "Tokyo"),
                new City("Osaka", "Osaka"),
                new City("Yokohama", "Yokohama"),
                new City("Nagoya", "Nagoya"),
                new City("Sapporo", "Sapporo"),
                new City("Fukuoka", "Fukuoka"),
                new City("Kyoto", "Kyoto"),
                new City("Kobe", "Kobe"),
                new City("Kawasaki", "Kawasaki"),
                new City("Saitama", "Saitama")
            )),
            new Country("Jordan", List.of(
                new City("Amman", "Amman")
            )),
            new Country("Kazakhstan", List.of(
                new City("Almaty", "Almaty"),
                new City("Astana", "Astana")
            )),
            new Country("Kenya", List.of(
                new City("Nairobi", "Nairobi"),
                new City("Mombasa", "Mombasa")
            )),
            new Country("Kuwait", List.of(
                new City("Kuwait City", "Kuwait City")
            )),
            new Country("Malaysia", List.of(
                new City("Kuala Lumpur", "Kuala Lumpur"),
                new City("George Town", "George Town, Penang"),
                new City("Johor Bahru", "Johor Bahru"),
                new City("Kota Kinabalu", "Kota Kinabalu")
            )),
            new Country("Mexico", List.of(
                new City("Mexico City", "Mexico City"),
                new City("Guadalajara", "Guadalajara"),
                new City("Monterrey", "Monterrey"),
                new City("Puebla", "Puebla"),
                new City("Tijuana", "Tijuana"),
                new City("Leon", "Leon"),
                new City("Cancun", "Cancun")
            )),
            new Country("Morocco", List.of(
                new City("Casablanca", "Casablanca"),
                new City("Rabat", "Rabat"),
                new City("Marrakech", "Marrakech")
            )),
            new Country("Myanmar", List.of(
                new City("Yangon", "Yangon"),
                new City("Mandalay", "Mandalay")
            )),
            new Country("Nepal", List.of(
                new City("Kathmandu", "Kathmandu"),
                new City("Pokhara", "Pokhara")
            )),
            new Country("Netherlands", List.of(
                new City("Amsterdam", "Amsterdam"),
                new City("Rotterdam", "Rotterdam"),
                new City("The Hague", "The Hague"),
                new City("Utrecht", "Utrecht")
            )),
            new Country("New Zealand", List.of(
                new City("Auckland", "Auckland"),
                new City("Wellington", "Wellington"),
                new City("Christchurch", "Christchurch")
            )),
            new Country("Nigeria", List.of(
                new City("Lagos", "Lagos"),
                new City("Abuja", "Abuja"),
                new City("Port Harcourt", "Port Harcourt"),
                new City("Ibadan", "Ibadan"),
                new City("Kano", "Kano")
            )),
            new Country("Norway", List.of(
                new City("Oslo", "Oslo"),
                new City("Bergen", "Bergen")
            )),
            new Country("Oman", List.of(
                new City("Muscat", "Muscat")
            )),
            new Country("Pakistan", List.of(
                new City("Karachi", "Karachi"),
                new City("Lahore", "Lahore"),
                new City("Islamabad", "Islamabad"),
                new City("Faisalabad", "Faisalabad"),
                new City("Rawalpindi", "Rawalpindi")
            )),
            new Country("Panama", List.of(
                new City("Panama City", "Panama City")
            )),
            new Country("Paraguay", List.of(
                new City("Asuncion", "Asuncion")
            )),
            new Country("Peru", List.of(
                new City("Lima", "Lima"),
                new City("Arequipa", "Arequipa"),
                new City("Cusco", "Cusco")
            )),
            new Country("Philippines", List.of(
                new City("Manila", "Manila"),
                new City("Quezon City", "Quezon City"),
                new City("Davao City", "Davao City"),
                new City("Cebu City", "Cebu City"),
                new City("Zamboanga", "Zamboanga")
            )),
            new Country("Poland", List.of(
                new City("Warsaw", "Warsaw"),
                new City("Krakow", "Krakow"),
                new City("Wroclaw", "Wroclaw"),
                new City("Poznan", "Poznan"),
                new City("Gdansk", "Gdansk")
            )),
            new Country("Portugal", List.of(
                new City("Lisbon", "Lisbon"),
                new City("Porto", "Porto")
            )),
            new Country("Puerto Rico", List.of(
                new City("San Juan", "San Juan, PR")
            )),
            new Country("Qatar", List.of(
                new City("Doha", "Doha")
            )),
            new Country("Romania", List.of(
                new City("Bucharest", "Bucharest"),
                new City("Cluj-Napoca", "Cluj-Napoca")
            )),
            new Country("Russia", List.of(
                new City("Moscow", "Moscow"),
                new City("Saint Petersburg", "Saint Petersburg"),
                new City("Novosibirsk", "Novosibirsk"),
                new City("Yekaterinburg", "Yekaterinburg"),
                new City("Kazan", "Kazan"),
                new City("Vladivostok", "Vladivostok")
            )),
            new Country("Saudi Arabia", List.of(
                new City("Riyadh", "Riyadh"),
                new City("Jeddah", "Jeddah"),
                new City("Mecca", "Mecca"),
                new City("Dammam", "Dammam")
            )),
            new Country("Singapore", List.of(
                new City("Singapore", "Singapore")
            )),
            new Country("South Africa", List.of(
                new City("Johannesburg", "Johannesburg"),
                new City("Cape Town", "Cape Town"),
                new City("Durban", "Durban"),
                new City("Pretoria", "Pretoria"),
                new City("Port Elizabeth", "Port Elizabeth")
            )),
            new Country("South Korea", List.of(
                new City("Seoul", "Seoul"),
                new City("Busan", "Busan"),
                new City("Incheon", "Incheon"),
                new City("Daegu", "Daegu"),
                new City("Daejeon", "Daejeon"),
                new City("Gwangju", "Gwangju")
            )),
            new Country("Spain", List.of(
                new City("Madrid", "Madrid"),
                new City("Barcelona", "Barcelona"),
                new City("Valencia", "Valencia"),
                new City("Seville", "Seville"),
                new City("Bilbao", "Bilbao"),
                new City("Malaga", "Malaga"),
                new City("Zaragoza", "Zaragoza")
            )),
            new Country("Sri Lanka", List.of(
                new City("Colombo", "Colombo"),
                new City("Kandy", "Kandy")
            )),
            new Country("Sweden", List.of(
                new City("Stockholm", "Stockholm"),
                new City("Gothenburg", "Gothenburg"),
                new City("Malmo", "Malmo")
            )),
            new Country("Switzerland", List.of(
                new City("Zurich", "Zurich"),
                new City("Geneva", "Geneva"),
                new City("Basel", "Basel"),
                new City("Bern", "Bern")
            )),
            new Country("Taiwan", List.of(
                new City("Taipei", "Taipei"),
                new City("Kaohsiung", "Kaohsiung")
            )),
            new Country("Tanzania", List.of(
                new City("Dar es Salaam", "Dar es Salaam"),
                new City("Dodoma", "Dodoma")
            )),
            new Country("Thailand", List.of(
                new City("Bangkok", "Bangkok"),
                new City("Phuket", "Phuket"),
                new City("Chiang Mai", "Chiang Mai"),
                new City("Pattaya", "Pattaya")
            )),
            new Country("Turkey", List.of(
                new City("Istanbul", "Istanbul"),
                new City("Ankara", "Ankara"),
                new City("Izmir", "Izmir"),
                new City("Bursa", "Bursa"),
                new City("Antalya", "Antalya")
            )),
            new Country("UAE", List.of(
                new City("Dubai", "Dubai"),
                new City("Abu Dhabi", "Abu Dhabi"),
                new City("Sharjah", "Sharjah")
            )),
            new Country("UK", List.of(
                new City("London", "London"),
                new City("Birmingham", "Birmingham"),
                new City("Manchester", "Manchester"),
                new City("Glasgow", "Glasgow"),
                new City("Liverpool", "Liverpool"),
                new City("Edinburgh", "Edinburgh"),
                new City("Leeds", "Leeds"),
                new City("Bristol", "Bristol"),
                new City("Sheffield", "Sheffield"),
                new City("Belfast", "Belfast")
            )),
            new Country("Ukraine", List.of(
                new City("Kyiv", "Kyiv"),
                new City("Kharkiv", "Kharkiv"),
                new City("Odesa", "Odesa")
            )),
            new Country("Uruguay", List.of(
                new City("Montevideo", "Montevideo")
            )),
            new Country("USA", List.of(
                new City("New York", "New York, NY"),
                new City("Los Angeles", "Los Angeles, CA"),
                new City("Chicago", "Chicago, IL"),
                new City("Houston", "Houston, TX"),
                new City("Phoenix", "Phoenix, AZ"),
                new City("Philadelphia", "Philadelphia, PA"),
                new City("San Antonio", "San Antonio, TX"),
                new City("San Diego", "San Diego, CA"),
                new City("Dallas", "Dallas, TX"),
                new City("San Jose", "San Jose, CA"),
                new City("Austin", "Austin, TX"),
                new City("Jacksonville", "Jacksonville, FL"),
                new City("San Francisco", "San Francisco, CA"),
                new City("Seattle", "Seattle, WA"),
                new City("Denver", "Denver, CO"),
                new City("Washington DC", "Washington, DC"),
                new City("Boston", "Boston, MA"),
                new City("Nashville", "Nashville, TN"),
                new City("Portland", "Portland, OR"),
                new City("Las Vegas", "Las Vegas, NV")
            )),
            new Country("Uzbekistan", List.of(
                new City("Tashkent", "Tashkent"),
                new City("Samarkand", "Samarkand")
            )),
            new Country("Venezuela", List.of(
                new City("Caracas", "Caracas"),
                new City("Maracaibo", "Maracaibo")
            )),
            new Country("Vietnam", List.of(
                new City("Ho Chi Minh City", "Ho Chi Minh City"),
                new City("Hanoi", "Hanoi"),
                new City("Da Nang", "Da Nang"),
                new City("Hai Phong", "Hai Phong")
            ))
        );
    }

    private static final List<String> COUNTRY_NAMES = COUNTRIES.stream()
        .map(Country::name)
        .toList();

    public static int getCountryCount() {
        return COUNTRIES.size();
    }

    public static String getCountryName(int index) {
        if (index < 0 || index >= COUNTRIES.size()) return null;
        return COUNTRIES.get(index).name();
    }

    public static int getCityCountInCountry(int countryIndex) {
        if (countryIndex < 0 || countryIndex >= COUNTRIES.size()) return 0;
        return COUNTRIES.get(countryIndex).cities().size();
    }

    public static String getCityName(int countryIndex, int cityIndex) {
        if (countryIndex < 0 || countryIndex >= COUNTRIES.size()) return null;
        var cities = COUNTRIES.get(countryIndex).cities();
        if (cityIndex < 0 || cityIndex >= cities.size()) return null;
        return cities.get(cityIndex).name();
    }

    public static void displayCountries() {
        System.out.println("\n==============================");
        System.out.println("   Select a Country");
        System.out.println("==============================");
        for (int i = 0; i < COUNTRIES.size(); i++) {
            var c = COUNTRIES.get(i);
            System.out.printf("  %3d. %-30s (%d cities)%n", i + 1, c.name(), c.cities().size());
        }
        System.out.println("    0. Exit");
        System.out.print("Enter choice (0-" + COUNTRIES.size() + "): ");
    }

    public static void displayCities(int countryIndex) {
        var country = COUNTRIES.get(countryIndex);
        System.out.println("\n--- Cities in " + country.name() + " ---");
        var cities = country.cities();
        for (int i = 0; i < cities.size(); i++) {
            System.out.printf("  %3d. %s%n", i + 1, cities.get(i).display());
        }
        System.out.println("    0. Back to countries");
        System.out.print("Enter choice (0-" + cities.size() + "): ");
    }

    public static List<Country> getCountries() {
        return COUNTRIES;
    }
}
