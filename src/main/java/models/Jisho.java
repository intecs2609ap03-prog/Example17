package models;

import java.util.HashMap;
import java.util.Map;

public class Jisho {
	private static final Map<String, String> REPOSITORY;
	
	static {
		REPOSITORY = new HashMap<String, String>();
	}
	
	public static String Search(String ward) {
		var result =  REPOSITORY.get(ward);
		if(result == null) throw new JishoException("英単語: " + ward + " で検索しましたが発見できませんでした。");
		return result;
	}
	
	public static void Register(String en, String jp) {
		var isExists = REPOSITORY.containsKey(en);
		if (isExists) throw new JishoException("英単語: " + en + " はすでに登録済みです。");
		REPOSITORY.put(en, jp);
	}
}
