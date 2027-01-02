package com.kapoorlabs.kiara.test.util;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.util.Arrays;
import java.util.List;

import org.junit.Test;

import com.kapoorlabs.kiara.domain.SpellCheckTrie;
import com.kapoorlabs.kiara.util.SpellCheckUtil;

public class SpellCheckUtilTest {

    @Test
    public void SpellCheckUtilTest_1() {
        SpellCheckTrie spellCheckTrie = new SpellCheckTrie();
        assertEquals(null, SpellCheckUtil.getOneEditKeyword(null, spellCheckTrie));
    }

    @Test
    public void SpellCheckUtilTest_2() {
        SpellCheckTrie spellCheckTrie = new SpellCheckTrie();
        assertEquals(null, SpellCheckUtil.getOneEditKeyword("", spellCheckTrie));
    }

    @Test
    public void SpellCheckUtilTest_3() {
        SpellCheckTrie spellCheckTrie = new SpellCheckTrie();
        assertEquals(null, SpellCheckUtil.getOneEditKeyword("test", spellCheckTrie));
    }

    //auto correct is done for strings at least 4 character long
    @Test
    public void SpellCheckUtilTest_4() {
        SpellCheckTrie spellCheckTrie = new SpellCheckTrie();
        spellCheckTrie.insert("a");
        assertEquals(null, SpellCheckUtil.getOneEditKeyword("t", spellCheckTrie));
    }

    //auto correct is done for strings at least 4 character long
    @Test
    public void SpellCheckUtilTest_5() {
        SpellCheckTrie spellCheckTrie = new SpellCheckTrie();
        spellCheckTrie.insert("a");
        assertEquals(null, SpellCheckUtil.getOneEditKeyword("a", spellCheckTrie));
    }

    @Test
    public void SpellCheckUtilTest_6() {
        SpellCheckTrie spellCheckTrie = new SpellCheckTrie();
        spellCheckTrie.insert("test");
        assertEquals("test", SpellCheckUtil.getOneEditKeyword("test", spellCheckTrie));
    }

    @Test
    public void SpellCheckUtilTest_7() {
        SpellCheckTrie spellCheckTrie = new SpellCheckTrie();
        spellCheckTrie.insert("test");
        assertEquals("test", SpellCheckUtil.getOneEditKeyword("tests", spellCheckTrie));
    }

    @Test
    public void SpellCheckUtilTest_8() {
        SpellCheckTrie spellCheckTrie = new SpellCheckTrie();
        spellCheckTrie.insert("test");
        assertEquals("test", SpellCheckUtil.getOneEditKeyword("best", spellCheckTrie));
    }

    @Test
    public void SpellCheckUtilTest_9() {
        SpellCheckTrie spellCheckTrie = new SpellCheckTrie();
        spellCheckTrie.insert("test");
        spellCheckTrie.insert("best");
        assertEquals("best", SpellCheckUtil.getOneEditKeyword("best", spellCheckTrie));
    }

    //When one option becomes ambiguous, higher order alphabet takes preference.
    @Test
    public void SpellCheckUtilTest_10() {
        SpellCheckTrie spellCheckTrie = new SpellCheckTrie();
        spellCheckTrie.insert("test");
        spellCheckTrie.insert("best");
        assertEquals("test", SpellCheckUtil.getOneEditKeyword("cest", spellCheckTrie));
    }

    @Test
    public void SpellCheckUtilTest_11() {
        SpellCheckTrie spellCheckTrie = new SpellCheckTrie();
        spellCheckTrie.insert("test");
        spellCheckTrie.insert("bests");
        assertEquals(null, SpellCheckUtil.getOneEditKeyword("cests", spellCheckTrie));
    }

    @Test
    public void SpellCheckUtilTest_12() {
        SpellCheckTrie spellCheckTrie = new SpellCheckTrie();
        spellCheckTrie.insert("test");
        spellCheckTrie.insert("tent");
        spellCheckTrie.insert("bests");
        assertEquals("test", SpellCheckUtil.getOneEditKeyword("temt", spellCheckTrie));
    }

    @Test
    public void SpellCheckUtilTest_13() {
        SpellCheckTrie spellCheckTrie = new SpellCheckTrie();
        spellCheckTrie.insert("chest");
        assertEquals("chest", SpellCheckUtil.getOneEditKeyword("hest", spellCheckTrie));
    }

    @Test
    public void SpellCheckUtilTest_14() {
        SpellCheckTrie spellCheckTrie = new SpellCheckTrie();
        spellCheckTrie.insert("test");
        assertEquals("test", SpellCheckUtil.getOneEditKeyword("btest", spellCheckTrie));
    }

    @Test
    public void SpellCheckUtilTest_15() {
        SpellCheckTrie spellCheckTrie = new SpellCheckTrie();
        spellCheckTrie.insert("light");
        spellCheckTrie.insert("bulb");
        spellCheckTrie.insert("switch");
        spellCheckTrie.insert("camera");
        spellCheckTrie.insert("lock");
        spellCheckTrie.insert("phillips");
        assertEquals("bulb", SpellCheckUtil.getOneEditKeyword("bilb", spellCheckTrie));
        assertEquals("camera", SpellCheckUtil.getOneEditKeyword("camra", spellCheckTrie));
        assertEquals("lock", SpellCheckUtil.getOneEditKeyword("loxk", spellCheckTrie));
        assertEquals("light", SpellCheckUtil.getOneEditKeyword("ligt", spellCheckTrie));
        assertEquals("lock", SpellCheckUtil.getOneEditKeyword("dock", spellCheckTrie));
        assertEquals("phillips", SpellCheckUtil.getOneEditKeyword("philips", spellCheckTrie));
        assertEquals("light", SpellCheckUtil.getOneEditKeyword("ligh", spellCheckTrie));
        assertEquals("light", SpellCheckUtil.getOneEditKeyword("lighta", spellCheckTrie));
    }
    
    @Test
    public void SpellCheckUtilTest_16() {
        SpellCheckTrie spellCheckTrie = new SpellCheckTrie();

        spellCheckTrie.insert("philips");
        assertEquals("philips", SpellCheckUtil.getOneEditKeyword("philipr", spellCheckTrie));

    }

    private static SpellCheckTrie dictionary(String... keywords) {
        SpellCheckTrie spellCheckTrie = new SpellCheckTrie();
        for (String keyword : keywords) {
            spellCheckTrie.insert(keyword);
        }
        return spellCheckTrie;
    }

    private static SpellCheckTrie shoppingDictionary() {
        return dictionary("car", "cart", "care", "cat", "dog", "do");
    }

    @Test
    public void getTextPredictions_nullPrefix_returnsNoPredictions() {
        assertEquals(0, SpellCheckUtil.getTextPredictions(null, shoppingDictionary(), 10).size());
    }

    @Test
    public void getTextPredictions_emptyOrBlankPrefix_returnsNoPredictions() {
        SpellCheckTrie spellCheckTrie = shoppingDictionary();

        assertEquals(0, SpellCheckUtil.getTextPredictions("", spellCheckTrie, 10).size());
        assertEquals(0, SpellCheckUtil.getTextPredictions("   ", spellCheckTrie, 10).size());
    }

    @Test
    public void getTextPredictions_prefixThatIsNotInTheTrie_returnsNoPredictions() {
        assertEquals(0, SpellCheckUtil.getTextPredictions("zebra", shoppingDictionary(), 10).size());
    }

    @Test
    public void getTextPredictions_emptyTrie_returnsNoPredictions() {
        assertEquals(0, SpellCheckUtil.getTextPredictions("car", new SpellCheckTrie(), 10).size());
    }

    @Test
    public void getTextPredictions_returnsEveryKeywordThatStartsWithThePrefix() {
        List<String> predictions = SpellCheckUtil.getTextPredictions("ca", shoppingDictionary(), 10);

        assertEquals(4, predictions.size());
        assertTrue(predictions.containsAll(Arrays.asList("car", "cart", "care", "cat")));
    }

    @Test
    public void getTextPredictions_keywordThatIsAlsoAPrefix_returnsItselfAndItsCompletions() {
        List<String> predictions = SpellCheckUtil.getTextPredictions("car", shoppingDictionary(), 10);

        assertEquals(3, predictions.size());
        assertTrue(predictions.containsAll(Arrays.asList("car", "cart", "care")));
        assertFalse(predictions.contains("cat"));
    }

    @Test
    public void getTextPredictions_keywordWithoutCompletions_returnsOnlyItself() {
        assertEquals(Arrays.asList("dog"), SpellCheckUtil.getTextPredictions("dog", shoppingDictionary(), 10));
    }

    @Test
    public void getTextPredictions_stopsAtTheResultLimit() {
        List<String> predictions = SpellCheckUtil.getTextPredictions("ca", shoppingDictionary(), 2);

        assertEquals(2, predictions.size());
        for (String prediction : predictions) {
            assertTrue(prediction, prediction.startsWith("ca"));
        }
    }

    @Test
    public void getTextPredictions_limitOfZero_returnsNoPredictions() {
        assertEquals(0, SpellCheckUtil.getTextPredictions("ca", shoppingDictionary(), 0).size());
    }

    @Test
    public void getTextPredictions_negativeLimit_returnsNoPredictions() {
        assertEquals(0, SpellCheckUtil.getTextPredictions("ca", shoppingDictionary(), -1).size());
    }

    @Test
    public void getTextPredictions_limitLargerThanTheMatches_returnsEveryMatch() {
        List<String> predictions = SpellCheckUtil.getTextPredictions("do", shoppingDictionary(), 100);

        assertEquals(2, predictions.size());
        assertTrue(predictions.containsAll(Arrays.asList("do", "dog")));
    }

    @Test
    public void getTextPredictions_prefixInDifferentCase_returnsNoPredictions() {
        assertEquals(0, SpellCheckUtil.getTextPredictions("Ca", shoppingDictionary(), 10).size());
    }
}
