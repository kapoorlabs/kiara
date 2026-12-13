package com.kapoorlabs.kiara.test.util;

import static org.junit.Assert.assertEquals;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;

import org.junit.Test;

import com.kapoorlabs.kiara.domain.SdqlNode;
import com.kapoorlabs.kiara.util.LogicalUtil;

public class LogicalUtilTest {
	
	
	@Test
	public void LogicalUtilTest_1_getCollectionSize() {
		assertEquals(0, LogicalUtil.getCollectionSize(null));
	}
	
	@Test
	public void LogicalUtilTest_2_getCollectionSize() {
		ArrayList<ArrayList<SdqlNode>> nodeCollection = new ArrayList<>();
		assertEquals(0, LogicalUtil.getCollectionSize(nodeCollection));
	}
	
	@Test
	public void LogicalUtilTest_3_getCollectionSize() {
		ArrayList<ArrayList<SdqlNode>> nodeCollection = new ArrayList<>();
		ArrayList<SdqlNode> col1 = new ArrayList<>();
		col1.add(new SdqlNode("1", null));
		
		nodeCollection.add(col1);
		assertEquals(1, LogicalUtil.getCollectionSize(nodeCollection));
	}
	
	@Test
	public void LogicalUtilTest_4_getCollectionSize() {
		ArrayList<ArrayList<SdqlNode>> nodeCollection = new ArrayList<>();
		ArrayList<SdqlNode> col1 = new ArrayList<>();
		col1.add(new SdqlNode("1", null));
		col1.add(new SdqlNode("2", null));
		
		nodeCollection.add(col1);
		assertEquals(2, LogicalUtil.getCollectionSize(nodeCollection));
	}
	
	@Test
	public void LogicalUtilTest_5_getCollectionSize() {
		ArrayList<ArrayList<SdqlNode>> nodeCollection = new ArrayList<>();
		ArrayList<SdqlNode> col1 = new ArrayList<>();
		col1.add(new SdqlNode("1", null));
		col1.add(new SdqlNode("2", null));
		
		ArrayList<SdqlNode> col2 = new ArrayList<>();
		col1.add(new SdqlNode("1", null));
		col1.add(new SdqlNode("2", null));
		
		nodeCollection.add(col1);
		nodeCollection.add(col2);
		assertEquals(4, LogicalUtil.getCollectionSize(nodeCollection));
	}
	
	@Test
	public void LogicalUtilTest_6_getCollectionSize() {
		ArrayList<ArrayList<SdqlNode>> nodeCollection = new ArrayList<>();
		ArrayList<SdqlNode> col1 = new ArrayList<>();
		
		for(long i = 0; i < 1000; i++) {
			col1.add(new SdqlNode(null, new Double(i)));
		}
		nodeCollection.add(col1);

		assertEquals(1000, LogicalUtil.getCollectionSize(nodeCollection));
	}
	
	@Test
	public void LogicalUtilTest_7_getDuplicatesFromCollection() {
		assertEquals(0, LogicalUtil.getDuplicatesFromCollection(null,null).size());
	}
	
	@Test
	public void LogicalUtilTest_8_getDuplicatesFromCollection() {
		ArrayList<ArrayList<SdqlNode>> colA = new ArrayList<>();
		ArrayList<SdqlNode> col1 = new ArrayList<>();
		col1.add(new SdqlNode("1", null));
		col1.add(new SdqlNode("2", null));
		colA.add(col1);
		assertEquals(0, LogicalUtil.getDuplicatesFromCollection(colA,null).size());
		assertEquals(0, LogicalUtil.getDuplicatesFromCollection(null,colA).size());
	}
	
	@Test
	public void LogicalUtilTest_9_getDuplicatesFromCollection() {
		ArrayList<ArrayList<SdqlNode>> colA = new ArrayList<>();
		ArrayList<ArrayList<SdqlNode>> colB = new ArrayList<>();
		ArrayList<SdqlNode> col1 = new ArrayList<>();
		col1.add(new SdqlNode("1", null));
		col1.add(new SdqlNode("2", null));
		colA.add(col1);
		assertEquals(0, LogicalUtil.getDuplicatesFromCollection(colA,colB).size());
		assertEquals(0, LogicalUtil.getDuplicatesFromCollection(colB,colA).size());
	}
	
	@Test
	public void LogicalUtilTest_10_getDuplicatesFromCollection() {
		ArrayList<ArrayList<SdqlNode>> colA = new ArrayList<>();
		ArrayList<ArrayList<SdqlNode>> colB = new ArrayList<>();
		ArrayList<SdqlNode> col1 = new ArrayList<>();
		col1.add(new SdqlNode("1", null));
		col1.add(new SdqlNode("2", null));
		colA.add(col1);
		
		ArrayList<SdqlNode> col2 = new ArrayList<>();
		col2.add(new SdqlNode("1", null));
		col2.add(new SdqlNode("3", null));
		col2.add(new SdqlNode("4", null));
		colB.add(col2);
		assertEquals(1, LogicalUtil.getDuplicatesFromCollection(colA,colB).size());
		assertEquals(new SdqlNode("1", null), LogicalUtil.getDuplicatesFromCollection(colA,colB).get(0).get(0));

	}
	
	@Test
	public void LogicalUtilTest_11_getDuplicatesFromCollection() {
		ArrayList<ArrayList<SdqlNode>> colA = new ArrayList<>();
		ArrayList<ArrayList<SdqlNode>> colB = new ArrayList<>();
		ArrayList<SdqlNode> col1 = new ArrayList<>();
		col1.add(new SdqlNode("1", null));
		col1.add(new SdqlNode("2", null));
		colA.add(col1);
		
		ArrayList<SdqlNode> col2 = new ArrayList<>();
		col2.add(new SdqlNode("1", null));
		col2.add(new SdqlNode("3", null));
		col2.add(new SdqlNode("4", null));
		colB.add(col2);
		assertEquals(1, LogicalUtil.getDuplicatesFromCollection(colA,colB).size());
		assertEquals(new SdqlNode("1", null), LogicalUtil.getDuplicatesFromCollection(colA,colB).get(0).get(0));

	}
	
	@Test
	public void LogicalUtilTest_12_getDuplicatesFromCollection() {
		ArrayList<ArrayList<SdqlNode>> colA = new ArrayList<>();
		ArrayList<ArrayList<SdqlNode>> colB = new ArrayList<>();
		ArrayList<SdqlNode> col1 = new ArrayList<>();
		col1.add(new SdqlNode("1", null));
		col1.add(new SdqlNode("2", null));
		colA.add(col1);
		
		ArrayList<SdqlNode> col2 = new ArrayList<>();
		col2.add(new SdqlNode("1", null));
		col2.add(new SdqlNode("3", null));
		col2.add(new SdqlNode("4", null));
		colB.add(col2);
		
		ArrayList<SdqlNode> col3 = new ArrayList<>();
		col3.add(new SdqlNode("2", null));
		col3.add(new SdqlNode("5", null));
		col3.add(new SdqlNode("6", null));
		colB.add(col3);
		assertEquals(2, LogicalUtil.getDuplicatesFromCollection(colA,colB).size());
		assertEquals(new SdqlNode("1", null), LogicalUtil.getDuplicatesFromCollection(colA,colB).get(0).get(0));
		assertEquals(new SdqlNode("2", null), LogicalUtil.getDuplicatesFromCollection(colA,colB).get(1).get(0));

	}
	
	@Test
	public void LogicalUtilTest_13_getDuplicatesFromCollection() {
		ArrayList<ArrayList<SdqlNode>> colA = new ArrayList<>();
		ArrayList<ArrayList<SdqlNode>> colB = new ArrayList<>();
		ArrayList<SdqlNode> col1 = new ArrayList<>();
		col1.add(new SdqlNode("1", null));
		col1.add(new SdqlNode("2", null));
		colA.add(col1);
		
		ArrayList<SdqlNode> col2 = new ArrayList<>();
		col2.add(new SdqlNode("1", null));
		col2.add(new SdqlNode("3", null));
		col2.add(new SdqlNode("4", null));
		colB.add(col2);
		
		ArrayList<SdqlNode> col3 = new ArrayList<>();
		col3.add(new SdqlNode("2", null));
		col3.add(new SdqlNode("1", null));
		col3.add(new SdqlNode("3", null));
		colB.add(col3);
		assertEquals(2, LogicalUtil.getDuplicatesFromCollection(colA,colB).size());
		assertEquals(new SdqlNode("1", null), LogicalUtil.getDuplicatesFromCollection(colA,colB).get(0).get(0));
		assertEquals(new SdqlNode("2", null), LogicalUtil.getDuplicatesFromCollection(colA,colB).get(1).get(0));

	}
	
	@Test
	public void LogicalUtilTest_14_binarySearchCurrentNodes() {
		
		assertEquals(new ArrayList<>(), LogicalUtil.binarySearchCurrentNodes(new ArrayList<>(), new ArrayList<>()));

	}
	
	@Test
	public void LogicalUtilTest_15_binarySearchCurrentNodes() {
		
		ArrayList<ArrayList<SdqlNode>> prevColl = new ArrayList<>();
		ArrayList<ArrayList<SdqlNode>> currColl = new ArrayList<>();
		
		ArrayList<SdqlNode> prevSubColl = new ArrayList<>();
		SdqlNode sdqlNode = new SdqlNode("1", null);
		sdqlNode.setLowerBound(1);
		sdqlNode.setUpperBound(10);
		prevSubColl.add(sdqlNode);
		
		sdqlNode = new SdqlNode("2", null);
		sdqlNode.setLowerBound(11);
		sdqlNode.setUpperBound(15);
		prevSubColl.add(sdqlNode);
		
		prevColl.add(prevSubColl);
		
		ArrayList<SdqlNode> currSubColl = new ArrayList<>();
		sdqlNode = new SdqlNode("3", null);
		sdqlNode.setLowerBound(5);
		sdqlNode.setUpperBound(7);
		currSubColl.add(sdqlNode);
		
		sdqlNode = new SdqlNode("4", null);
		sdqlNode.setLowerBound(16);
		sdqlNode.setUpperBound(17);
		currSubColl.add(sdqlNode);
		
		currColl.add(currSubColl);
		
		
		assertEquals(1, LogicalUtil.binarySearchCurrentNodes(prevColl, currColl).size());
		assertEquals("3", LogicalUtil.binarySearchCurrentNodes(prevColl, currColl).get(0).get(0).getStringValue());

	}
	
	@Test
	public void LogicalUtilTest_16_binarySearchCurrentNodes() {
		
		ArrayList<ArrayList<SdqlNode>> prevColl = new ArrayList<>();
		ArrayList<ArrayList<SdqlNode>> currColl = new ArrayList<>();
		
		ArrayList<SdqlNode> prevSubColl = new ArrayList<>();
		SdqlNode sdqlNode = new SdqlNode("1", null);
		sdqlNode.setLowerBound(1);
		sdqlNode.setUpperBound(10);
		prevSubColl.add(sdqlNode);
		
		sdqlNode = new SdqlNode("2", null);
		sdqlNode.setLowerBound(11);
		sdqlNode.setUpperBound(15);
		prevSubColl.add(sdqlNode);
		
		prevColl.add(prevSubColl);
		
		ArrayList<SdqlNode> currSubColl = new ArrayList<>();
		sdqlNode = new SdqlNode("3", null);
		sdqlNode.setLowerBound(25);
		sdqlNode.setUpperBound(27);
		currSubColl.add(sdqlNode);
		
		sdqlNode = new SdqlNode("4", null);
		sdqlNode.setLowerBound(16);
		sdqlNode.setUpperBound(17);
		currSubColl.add(sdqlNode);
		
		currColl.add(currSubColl);
		
		
		assertEquals(0, LogicalUtil.binarySearchCurrentNodes(prevColl, currColl).size());

	}
	
	@Test
	public void LogicalUtilTest_17_binarySearchCurrentNodes() {
		
		ArrayList<ArrayList<SdqlNode>> prevColl = new ArrayList<>();
		ArrayList<ArrayList<SdqlNode>> currColl = new ArrayList<>();
		
		ArrayList<SdqlNode> prevSubColl = new ArrayList<>();
		SdqlNode sdqlNode = new SdqlNode("1", null);
		sdqlNode.setLowerBound(1);
		sdqlNode.setUpperBound(10);
		prevSubColl.add(sdqlNode);
		
		sdqlNode = new SdqlNode("2", null);
		sdqlNode.setLowerBound(11);
		sdqlNode.setUpperBound(15);
		prevSubColl.add(sdqlNode);
		
		prevColl.add(prevSubColl);
		
		ArrayList<SdqlNode> currSubColl = new ArrayList<>();
		sdqlNode = new SdqlNode("3", null);
		sdqlNode.setLowerBound(5);
		sdqlNode.setUpperBound(7);
		currSubColl.add(sdqlNode);
		
		sdqlNode = new SdqlNode("4", null);
		sdqlNode.setLowerBound(12);
		sdqlNode.setUpperBound(13);
		currSubColl.add(sdqlNode);
		
		currColl.add(currSubColl);
		
		
		assertEquals(1, LogicalUtil.binarySearchCurrentNodes(prevColl, currColl).size());
		assertEquals("3", LogicalUtil.binarySearchCurrentNodes(prevColl, currColl).get(0).get(0).getStringValue());
		assertEquals("4", LogicalUtil.binarySearchCurrentNodes(prevColl, currColl).get(0).get(1).getStringValue());

	}
	
	@Test
	public void LogicalUtilTest_18_binarySearchCurrentNodes() {
		
		ArrayList<ArrayList<SdqlNode>> prevColl = new ArrayList<>();
		ArrayList<ArrayList<SdqlNode>> currColl = new ArrayList<>();
		
		ArrayList<SdqlNode> prevSubColl = new ArrayList<>();
		SdqlNode sdqlNode = new SdqlNode("1", null);
		sdqlNode.setLowerBound(1);
		sdqlNode.setUpperBound(10);
		prevSubColl.add(sdqlNode);
		
		sdqlNode = new SdqlNode("2", null);
		sdqlNode.setLowerBound(11);
		sdqlNode.setUpperBound(15);
		prevSubColl.add(sdqlNode);
		
		prevColl.add(prevSubColl);
		
		prevSubColl = new ArrayList<>();
		sdqlNode = new SdqlNode("1", null);
		sdqlNode.setLowerBound(1);
		sdqlNode.setUpperBound(10);
		prevSubColl.add(sdqlNode);
		
		sdqlNode = new SdqlNode("3", null);
		sdqlNode.setLowerBound(21);
		sdqlNode.setUpperBound(25);
		prevSubColl.add(sdqlNode);
		
		prevColl.add(prevSubColl);
		
		ArrayList<SdqlNode> currSubColl = new ArrayList<>();
		sdqlNode = new SdqlNode("4", null);
		sdqlNode.setLowerBound(5);
		sdqlNode.setUpperBound(7);
		currSubColl.add(sdqlNode);
		
		sdqlNode = new SdqlNode("5", null);
		sdqlNode.setLowerBound(12);
		sdqlNode.setUpperBound(13);
		currSubColl.add(sdqlNode);
		
		currColl.add(currSubColl);
		
		
		assertEquals(1, LogicalUtil.binarySearchCurrentNodes(prevColl, currColl).size());
		assertEquals("4", LogicalUtil.binarySearchCurrentNodes(prevColl, currColl).get(0).get(0).getStringValue());
		assertEquals("5", LogicalUtil.binarySearchCurrentNodes(prevColl, currColl).get(0).get(1).getStringValue());

	}
	
	@Test
	public void LogicalUtilTest_19_binarySearchCurrentNodes() {
		
		ArrayList<ArrayList<SdqlNode>> prevColl = new ArrayList<>();
		ArrayList<ArrayList<SdqlNode>> currColl = new ArrayList<>();
		
		ArrayList<SdqlNode> prevSubColl = new ArrayList<>();
		SdqlNode sdqlNode = new SdqlNode("1", null);
		sdqlNode.setLowerBound(1);
		sdqlNode.setUpperBound(10);
		prevSubColl.add(sdqlNode);
		
		sdqlNode = new SdqlNode("2", null);
		sdqlNode.setLowerBound(11);
		sdqlNode.setUpperBound(15);
		prevSubColl.add(sdqlNode);
		
		prevColl.add(prevSubColl);
		
		prevSubColl = new ArrayList<>();
		sdqlNode = new SdqlNode("1", null);
		sdqlNode.setLowerBound(1);
		sdqlNode.setUpperBound(10);
		prevSubColl.add(sdqlNode);
		
		sdqlNode = new SdqlNode("3", null);
		sdqlNode.setLowerBound(21);
		sdqlNode.setUpperBound(25);
		prevSubColl.add(sdqlNode);
		
		prevColl.add(prevSubColl);
		
		ArrayList<SdqlNode> currSubColl = new ArrayList<>();
		sdqlNode = new SdqlNode("4", null);
		sdqlNode.setLowerBound(5);
		sdqlNode.setUpperBound(7);
		currSubColl.add(sdqlNode);
		
		currColl.add(currSubColl);
		currSubColl = new ArrayList<>();
		
		sdqlNode = new SdqlNode("5", null);
		sdqlNode.setLowerBound(12);
		sdqlNode.setUpperBound(13);
		currSubColl.add(sdqlNode);
		
		currColl.add(currSubColl);
		
		
		assertEquals(2, LogicalUtil.binarySearchCurrentNodes(prevColl, currColl).size());
		assertEquals("4", LogicalUtil.binarySearchCurrentNodes(prevColl, currColl).get(0).get(0).getStringValue());
		assertEquals("5", LogicalUtil.binarySearchCurrentNodes(prevColl, currColl).get(1).get(0).getStringValue());

	}
	
	@Test
	public void LogicalUtilTest_20_inverseBinarySearchCurrentNodes() {
		
		assertEquals(new ArrayList<>(), LogicalUtil.inverseBinarySearchCurrentNodes(new ArrayList<>(), new ArrayList<>()));

	}
	
	@Test
	public void LogicalUtilTest_21_inverseBinarySearchCurrentNodes() {
		
		ArrayList<ArrayList<SdqlNode>> prevColl = new ArrayList<>();
		ArrayList<ArrayList<SdqlNode>> currColl = new ArrayList<>();
		
		ArrayList<SdqlNode> prevSubColl = new ArrayList<>();
		SdqlNode sdqlNode = new SdqlNode("1", null);
		sdqlNode.setLowerBound(1);
		sdqlNode.setUpperBound(10);
		prevSubColl.add(sdqlNode);
		
		sdqlNode = new SdqlNode("2", null);
		sdqlNode.setLowerBound(11);
		sdqlNode.setUpperBound(15);
		prevSubColl.add(sdqlNode);
		
		prevColl.add(prevSubColl);
		
		ArrayList<SdqlNode> currSubColl = new ArrayList<>();
		sdqlNode = new SdqlNode("3", null);
		sdqlNode.setLowerBound(5);
		sdqlNode.setUpperBound(7);
		currSubColl.add(sdqlNode);
		
		sdqlNode = new SdqlNode("4", null);
		sdqlNode.setLowerBound(16);
		sdqlNode.setUpperBound(17);
		currSubColl.add(sdqlNode);
		
		currColl.add(currSubColl);
		
		
		assertEquals(1, LogicalUtil.inverseBinarySearchCurrentNodes(prevColl, currColl).size());
		assertEquals("3", LogicalUtil.inverseBinarySearchCurrentNodes(prevColl, currColl).get(0).get(0).getStringValue());

	}
	
	@Test
	public void LogicalUtilTest_22_inverseBinarySearchCurrentNodes() {
		
		ArrayList<ArrayList<SdqlNode>> prevColl = new ArrayList<>();
		ArrayList<ArrayList<SdqlNode>> currColl = new ArrayList<>();
		
		ArrayList<SdqlNode> prevSubColl = new ArrayList<>();
		SdqlNode sdqlNode = new SdqlNode("1", null);
		sdqlNode.setLowerBound(1);
		sdqlNode.setUpperBound(10);
		prevSubColl.add(sdqlNode);
		
		sdqlNode = new SdqlNode("2", null);
		sdqlNode.setLowerBound(11);
		sdqlNode.setUpperBound(15);
		prevSubColl.add(sdqlNode);
		
		prevColl.add(prevSubColl);
		
		ArrayList<SdqlNode> currSubColl = new ArrayList<>();
		sdqlNode = new SdqlNode("3", null);
		sdqlNode.setLowerBound(5);
		sdqlNode.setUpperBound(7);
		currSubColl.add(sdqlNode);
		
		sdqlNode = new SdqlNode("4", null);
		sdqlNode.setLowerBound(16);
		sdqlNode.setUpperBound(17);
		currSubColl.add(sdqlNode);
		
		currColl.add(currSubColl);
		
		currSubColl = new ArrayList<>();
		sdqlNode = new SdqlNode("3", null);
		sdqlNode.setLowerBound(5);
		sdqlNode.setUpperBound(7);
		currSubColl.add(sdqlNode);
		
		currColl.add(currSubColl);
		
		
		assertEquals(1, LogicalUtil.inverseBinarySearchCurrentNodes(prevColl, currColl).size());
		assertEquals("3", LogicalUtil.inverseBinarySearchCurrentNodes(prevColl, currColl).get(0).get(0).getStringValue());

	}
	
	
	@Test
	public void LogicalUtilTest_23_inverseBinarySearchCurrentNodes() {
		
		ArrayList<ArrayList<SdqlNode>> prevColl = new ArrayList<>();
		ArrayList<ArrayList<SdqlNode>> currColl = new ArrayList<>();
		
		ArrayList<SdqlNode> prevSubColl = new ArrayList<>();
		SdqlNode sdqlNode = new SdqlNode("1", null);
		sdqlNode.setLowerBound(1);
		sdqlNode.setUpperBound(10);
		prevSubColl.add(sdqlNode);
		
		sdqlNode = new SdqlNode("2", null);
		sdqlNode.setLowerBound(11);
		sdqlNode.setUpperBound(15);
		prevSubColl.add(sdqlNode);
		
		prevColl.add(prevSubColl);
		
		ArrayList<SdqlNode> currSubColl = new ArrayList<>();
		sdqlNode = new SdqlNode("3", null);
		sdqlNode.setLowerBound(5);
		sdqlNode.setUpperBound(7);
		currSubColl.add(sdqlNode);
		
		sdqlNode = new SdqlNode("4", null);
		sdqlNode.setLowerBound(12);
		sdqlNode.setUpperBound(13);
		currSubColl.add(sdqlNode);
		
		currColl.add(currSubColl);
		
		currSubColl = new ArrayList<>();
		
		sdqlNode = new SdqlNode("5", null);
		sdqlNode.setLowerBound(2);
		sdqlNode.setUpperBound(3);
		currSubColl.add(sdqlNode);
		
		sdqlNode = new SdqlNode("3", null);
		sdqlNode.setLowerBound(5);
		sdqlNode.setUpperBound(7);
		currSubColl.add(sdqlNode);
		
		currColl.add(currSubColl);
		
		
		assertEquals(1, LogicalUtil.inverseBinarySearchCurrentNodes(prevColl, currColl).size());
		assertEquals("5", LogicalUtil.inverseBinarySearchCurrentNodes(prevColl, currColl).get(0).get(0).getStringValue());
		assertEquals("3", LogicalUtil.inverseBinarySearchCurrentNodes(prevColl, currColl).get(0).get(1).getStringValue());
		assertEquals("4", LogicalUtil.inverseBinarySearchCurrentNodes(prevColl, currColl).get(0).get(2).getStringValue());

	}
	
	@Test
	public void LogicalUtilTest_24_inverseBinarySearchCurrentNodes() {
		
		ArrayList<ArrayList<SdqlNode>> prevColl = new ArrayList<>();
		ArrayList<ArrayList<SdqlNode>> currColl = new ArrayList<>();
		
		ArrayList<SdqlNode> prevSubColl = new ArrayList<>();
		SdqlNode sdqlNode = new SdqlNode("1", null);
		sdqlNode.setLowerBound(1);
		sdqlNode.setUpperBound(10);
		prevSubColl.add(sdqlNode);
		
		sdqlNode = new SdqlNode("2", null);
		sdqlNode.setLowerBound(11);
		sdqlNode.setUpperBound(15);
		prevSubColl.add(sdqlNode);
		
		prevColl.add(prevSubColl);
		
		ArrayList<SdqlNode> currSubColl = new ArrayList<>();
		sdqlNode = new SdqlNode("3", null);
		sdqlNode.setLowerBound(5);
		sdqlNode.setUpperBound(7);
		currSubColl.add(sdqlNode);
		
		sdqlNode = new SdqlNode("4", null);
		sdqlNode.setLowerBound(12);
		sdqlNode.setUpperBound(13);
		currSubColl.add(sdqlNode);
		
		currColl.add(currSubColl);
		
		currSubColl = new ArrayList<>();
		

		
		sdqlNode = new SdqlNode("3", null);
		sdqlNode.setLowerBound(5);
		sdqlNode.setUpperBound(7);
		currSubColl.add(sdqlNode);
		
		sdqlNode = new SdqlNode("5", null);
		sdqlNode.setLowerBound(8);
		sdqlNode.setUpperBound(9);
		currSubColl.add(sdqlNode);
		
		currColl.add(currSubColl);
		
		
		assertEquals(1, LogicalUtil.inverseBinarySearchCurrentNodes(prevColl, currColl).size());
		assertEquals("3", LogicalUtil.inverseBinarySearchCurrentNodes(prevColl, currColl).get(0).get(0).getStringValue());
		assertEquals("5", LogicalUtil.inverseBinarySearchCurrentNodes(prevColl, currColl).get(0).get(1).getStringValue());
		assertEquals("4", LogicalUtil.inverseBinarySearchCurrentNodes(prevColl, currColl).get(0).get(2).getStringValue());

	}
	
	@Test
	public void LogicalUtilTest_25_inverseBinarySearchCurrentNodes() {
		
		ArrayList<ArrayList<SdqlNode>> prevColl = new ArrayList<>();
		ArrayList<ArrayList<SdqlNode>> currColl = new ArrayList<>();
		
		ArrayList<SdqlNode> prevSubColl = new ArrayList<>();
		SdqlNode sdqlNode = new SdqlNode("1", null);
		sdqlNode.setLowerBound(1);
		sdqlNode.setUpperBound(10);
		prevSubColl.add(sdqlNode);
		
		sdqlNode = new SdqlNode("2", null);
		sdqlNode.setLowerBound(11);
		sdqlNode.setUpperBound(15);
		prevSubColl.add(sdqlNode);
		
		prevColl.add(prevSubColl);
		
		prevSubColl = new ArrayList<>();
		sdqlNode = new SdqlNode("1", null);
		sdqlNode.setLowerBound(1);
		sdqlNode.setUpperBound(10);
		prevSubColl.add(sdqlNode);
		
		sdqlNode = new SdqlNode("3", null);
		sdqlNode.setLowerBound(21);
		sdqlNode.setUpperBound(30);
		prevSubColl.add(sdqlNode);
		
		prevColl.add(prevSubColl);
		
		ArrayList<SdqlNode> currSubColl = new ArrayList<>();
		sdqlNode = new SdqlNode("4", null);
		sdqlNode.setLowerBound(5);
		sdqlNode.setUpperBound(7);
		currSubColl.add(sdqlNode);
		
		sdqlNode = new SdqlNode("5", null);
		sdqlNode.setLowerBound(12);
		sdqlNode.setUpperBound(13);
		currSubColl.add(sdqlNode);
		
		currColl.add(currSubColl);
		
		currSubColl = new ArrayList<>();
		

		
		sdqlNode = new SdqlNode("4", null);
		sdqlNode.setLowerBound(5);
		sdqlNode.setUpperBound(7);
		currSubColl.add(sdqlNode);
		
		sdqlNode = new SdqlNode("6", null);
		sdqlNode.setLowerBound(8);
		sdqlNode.setUpperBound(9);
		currSubColl.add(sdqlNode);
		
		sdqlNode = new SdqlNode("7", null);
		sdqlNode.setLowerBound(28);
		sdqlNode.setUpperBound(29);
		currSubColl.add(sdqlNode);
		
		currColl.add(currSubColl);
		
		
		assertEquals(2, LogicalUtil.inverseBinarySearchCurrentNodes(prevColl, currColl).size());
		assertEquals(3, LogicalUtil.inverseBinarySearchCurrentNodes(prevColl, currColl).get(0).size());
		assertEquals(1, LogicalUtil.inverseBinarySearchCurrentNodes(prevColl, currColl).get(1).size());
		assertEquals("4", LogicalUtil.inverseBinarySearchCurrentNodes(prevColl, currColl).get(0).get(0).getStringValue());
		assertEquals("6", LogicalUtil.inverseBinarySearchCurrentNodes(prevColl, currColl).get(0).get(1).getStringValue());
		assertEquals("5", LogicalUtil.inverseBinarySearchCurrentNodes(prevColl, currColl).get(0).get(2).getStringValue());
		assertEquals("7", LogicalUtil.inverseBinarySearchCurrentNodes(prevColl, currColl).get(1).get(0).getStringValue());

	}

	@Test
	public void LogicalUtilTest_26_inverseBinarySearchCurrentNodes_emptyCurrentCollection() {

		ArrayList<ArrayList<SdqlNode>> prevColl = new ArrayList<>();
		ArrayList<ArrayList<SdqlNode>> currColl = new ArrayList<>();

		ArrayList<SdqlNode> prevSubColl = new ArrayList<>();
		prevSubColl.add(buildNode("1", 1, 10));
		prevColl.add(prevSubColl);

		assertEquals(new ArrayList<>(), LogicalUtil.inverseBinarySearchCurrentNodes(prevColl, currColl));

	}

	@Test
	public void LogicalUtilTest_27_inverseBinarySearchCurrentNodes_strictContainmentBoundaries() {

		ArrayList<ArrayList<SdqlNode>> prevColl = new ArrayList<>();
		ArrayList<ArrayList<SdqlNode>> currColl = new ArrayList<>();

		ArrayList<SdqlNode> prevSubColl = new ArrayList<>();
		prevSubColl.add(buildNode("P", 1, 10));
		prevColl.add(prevSubColl);

		ArrayList<SdqlNode> currSubColl = new ArrayList<>();
		currSubColl.add(buildNode("x", 0, 3));
		currSubColl.add(buildNode("y", 4, 6));
		currSubColl.add(buildNode("z", 7, 9));
		currSubColl.add(buildNode("w", 10, 12));
		currColl.add(currSubColl);

		ArrayList<ArrayList<SdqlNode>> result = LogicalUtil.inverseBinarySearchCurrentNodes(prevColl, currColl);

		assertEquals(1, result.size());
		assertEquals(2, result.get(0).size());
		assertEquals("y", result.get(0).get(0).getStringValue());
		assertEquals("z", result.get(0).get(1).getStringValue());

	}

	@Test
	public void LogicalUtilTest_28_inverseBinarySearchCurrentNodes_duplicateNodeAcrossCurrentLists() {

		ArrayList<ArrayList<SdqlNode>> prevColl = new ArrayList<>();
		ArrayList<ArrayList<SdqlNode>> currColl = new ArrayList<>();

		ArrayList<SdqlNode> prevSubColl = new ArrayList<>();
		prevSubColl.add(buildNode("P", 0, 100));
		prevColl.add(prevSubColl);

		SdqlNode duplicateNode = buildNode("A", 10, 20);

		ArrayList<SdqlNode> firstSubColl = new ArrayList<>();
		firstSubColl.add(duplicateNode);
		currColl.add(firstSubColl);

		ArrayList<SdqlNode> secondSubColl = new ArrayList<>();
		secondSubColl.add(duplicateNode);
		secondSubColl.add(buildNode("B", 30, 40));
		currColl.add(secondSubColl);

		ArrayList<ArrayList<SdqlNode>> result = LogicalUtil.inverseBinarySearchCurrentNodes(prevColl, currColl);

		assertEquals(1, result.size());
		assertEquals(2, result.get(0).size());
		assertEquals("A", result.get(0).get(0).getStringValue());
		assertEquals("B", result.get(0).get(1).getStringValue());

	}

	@Test
	public void LogicalUtilTest_29_inverseBinarySearchCurrentNodes_mergesCurrentListsSortedByLowerBound() {

		ArrayList<ArrayList<SdqlNode>> prevColl = new ArrayList<>();
		ArrayList<ArrayList<SdqlNode>> currColl = new ArrayList<>();

		ArrayList<SdqlNode> prevSubColl = new ArrayList<>();
		prevSubColl.add(buildNode("P", 0, 100));
		prevColl.add(prevSubColl);

		ArrayList<SdqlNode> firstSubColl = new ArrayList<>();
		firstSubColl.add(buildNode("C", 30, 40));
		currColl.add(firstSubColl);

		ArrayList<SdqlNode> secondSubColl = new ArrayList<>();
		secondSubColl.add(buildNode("A", 10, 20));
		currColl.add(secondSubColl);

		ArrayList<SdqlNode> thirdSubColl = new ArrayList<>();
		thirdSubColl.add(buildNode("B", 22, 28));
		currColl.add(thirdSubColl);

		ArrayList<ArrayList<SdqlNode>> result = LogicalUtil.inverseBinarySearchCurrentNodes(prevColl, currColl);

		assertEquals(1, result.size());
		assertEquals(3, result.get(0).size());
		assertEquals("A", result.get(0).get(0).getStringValue());
		assertEquals("B", result.get(0).get(1).getStringValue());
		assertEquals("C", result.get(0).get(2).getStringValue());

	}

	@Test
	public void LogicalUtilTest_30_inverseBinarySearchCurrentNodes_oneResultListPerPrevList() {

		ArrayList<ArrayList<SdqlNode>> prevColl = new ArrayList<>();
		ArrayList<ArrayList<SdqlNode>> currColl = new ArrayList<>();

		ArrayList<SdqlNode> firstPrevSubColl = new ArrayList<>();
		firstPrevSubColl.add(buildNode("P1", 0, 10));
		firstPrevSubColl.add(buildNode("P2", 20, 30));
		prevColl.add(firstPrevSubColl);

		ArrayList<SdqlNode> secondPrevSubColl = new ArrayList<>();
		secondPrevSubColl.add(buildNode("P3", 40, 50));
		prevColl.add(secondPrevSubColl);

		ArrayList<SdqlNode> currSubColl = new ArrayList<>();
		currSubColl.add(buildNode("A", 5, 8));
		currSubColl.add(buildNode("B", 22, 25));
		currSubColl.add(buildNode("C", 42, 45));
		currColl.add(currSubColl);

		ArrayList<ArrayList<SdqlNode>> result = LogicalUtil.inverseBinarySearchCurrentNodes(prevColl, currColl);

		assertEquals(2, result.size());
		assertEquals(2, result.get(0).size());
		assertEquals("A", result.get(0).get(0).getStringValue());
		assertEquals("B", result.get(0).get(1).getStringValue());
		assertEquals(1, result.get(1).size());
		assertEquals("C", result.get(1).get(0).getStringValue());

	}

	@Test
	public void LogicalUtilTest_31_inverseBinarySearchCurrentNodes_processesRepeatedPrevNodeOnce() {

		ArrayList<ArrayList<SdqlNode>> prevColl = new ArrayList<>();
		ArrayList<ArrayList<SdqlNode>> currColl = new ArrayList<>();

		SdqlNode repeatedNode = buildNode("P", 0, 10);

		ArrayList<SdqlNode> firstPrevSubColl = new ArrayList<>();
		firstPrevSubColl.add(repeatedNode);
		prevColl.add(firstPrevSubColl);

		ArrayList<SdqlNode> secondPrevSubColl = new ArrayList<>();
		secondPrevSubColl.add(repeatedNode);
		secondPrevSubColl.add(buildNode("Q", 20, 30));
		prevColl.add(secondPrevSubColl);

		ArrayList<SdqlNode> currSubColl = new ArrayList<>();
		currSubColl.add(buildNode("A", 5, 8));
		currSubColl.add(buildNode("B", 22, 25));
		currColl.add(currSubColl);

		ArrayList<ArrayList<SdqlNode>> result = LogicalUtil.inverseBinarySearchCurrentNodes(prevColl, currColl);

		assertEquals(2, result.size());
		assertEquals(1, result.get(0).size());
		assertEquals("A", result.get(0).get(0).getStringValue());
		assertEquals(1, result.get(1).size());
		assertEquals("B", result.get(1).get(0).getStringValue());

	}

	@Test
	public void LogicalUtilTest_32_inverseBinarySearchCurrentNodes_skipsPrevNodesWithoutQualifyingNodes() {

		ArrayList<ArrayList<SdqlNode>> prevColl = new ArrayList<>();
		ArrayList<ArrayList<SdqlNode>> currColl = new ArrayList<>();

		ArrayList<SdqlNode> prevSubColl = new ArrayList<>();
		prevSubColl.add(buildNode("P", 0, 10));
		prevSubColl.add(buildNode("Q", 20, 30));
		prevColl.add(prevSubColl);

		ArrayList<SdqlNode> currSubColl = new ArrayList<>();
		currSubColl.add(buildNode("B", 22, 25));
		currColl.add(currSubColl);

		ArrayList<ArrayList<SdqlNode>> result = LogicalUtil.inverseBinarySearchCurrentNodes(prevColl, currColl);

		assertEquals(1, result.size());
		assertEquals(1, result.get(0).size());
		assertEquals("B", result.get(0).get(0).getStringValue());

	}

	@Test
	public void LogicalUtilTest_33_inverseBinarySearchCurrentNodes_matchesReferenceOnRandomizedCollections() {

		Random random = new Random(42);

		for (int iteration = 0; iteration < 300; iteration++) {

			ArrayList<ArrayList<SdqlNode>> currColl = buildRandomCurrentCollection(random);
			ArrayList<ArrayList<SdqlNode>> prevColl = buildRandomPrevCollection(random, currColl);

			ArrayList<ArrayList<SdqlNode>> reference = referenceInverseBinarySearch(prevColl, currColl);
			ArrayList<ArrayList<SdqlNode>> result = LogicalUtil.inverseBinarySearchCurrentNodes(prevColl, currColl);

			assertEquals("iteration " + iteration, reference, result);

		}

	}

	private static SdqlNode buildNode(String value, int lowerBound, int upperBound) {
		SdqlNode sdqlNode = new SdqlNode(value, null);
		sdqlNode.setLowerBound(lowerBound);
		sdqlNode.setUpperBound(upperBound);
		return sdqlNode;
	}

	private static ArrayList<ArrayList<SdqlNode>> buildRandomCurrentCollection(Random random) {

		int leafCount = 5 + random.nextInt(15);
		ArrayList<SdqlNode> leaves = new ArrayList<>();
		int cursor = 0;
		for (int leafIndex = 0; leafIndex < leafCount; leafIndex++) {
			int width = 1 + random.nextInt(10);
			leaves.add(buildNode("L" + leafIndex, cursor, cursor + width));
			cursor = cursor + width + 2;
		}

		int keyCount = 1 + random.nextInt(5);
		ArrayList<ArrayList<SdqlNode>> currentColumnNodesCollection = new ArrayList<>();
		for (int keyIndex = 0; keyIndex < keyCount; keyIndex++) {
			currentColumnNodesCollection.add(new ArrayList<SdqlNode>());
		}
		for (SdqlNode leaf : leaves) {
			currentColumnNodesCollection.get(random.nextInt(keyCount)).add(leaf);
			if (random.nextInt(10) == 0) {
				ArrayList<SdqlNode> duplicateList = currentColumnNodesCollection.get(random.nextInt(keyCount));
				if (!duplicateList.contains(leaf)) {
					duplicateList.add(leaf);
				}
			}
		}
		for (ArrayList<SdqlNode> currentColumnNodes : currentColumnNodesCollection) {
			currentColumnNodes.sort((first, second) -> Integer.compare(first.getLowerBound(), second.getLowerBound()));
		}

		return currentColumnNodesCollection;

	}

	private static ArrayList<ArrayList<SdqlNode>> buildRandomPrevCollection(Random random,
			ArrayList<ArrayList<SdqlNode>> currentColumnNodesCollection) {

		ArrayList<SdqlNode> allCurrentNodes = new ArrayList<>();
		for (ArrayList<SdqlNode> currentColumnNodes : currentColumnNodesCollection) {
			for (SdqlNode currentColumnNode : currentColumnNodes) {
				if (!allCurrentNodes.contains(currentColumnNode)) {
					allCurrentNodes.add(currentColumnNode);
				}
			}
		}
		allCurrentNodes.sort((first, second) -> Integer.compare(first.getLowerBound(), second.getLowerBound()));

		int chunkCount = 1 + random.nextInt(3);
		int chunkSize = (allCurrentNodes.size() + chunkCount - 1) / chunkCount;
		ArrayList<SdqlNode> prevNodes = new ArrayList<>();
		for (int chunkIndex = 0; chunkIndex < chunkCount; chunkIndex++) {
			int start = chunkIndex * chunkSize;
			if (start >= allCurrentNodes.size()) {
				break;
			}
			int end = Math.min(start + chunkSize, allCurrentNodes.size()) - 1;
			prevNodes.add(buildNode("P" + chunkIndex, allCurrentNodes.get(start).getLowerBound() - 1,
					allCurrentNodes.get(end).getUpperBound() + 1));
		}

		int prevListCount = 1 + random.nextInt(3);
		ArrayList<ArrayList<SdqlNode>> prevColumnNodesCollection = new ArrayList<>();
		for (int listIndex = 0; listIndex < prevListCount; listIndex++) {
			prevColumnNodesCollection.add(new ArrayList<SdqlNode>());
		}
		for (SdqlNode prevNode : prevNodes) {
			prevColumnNodesCollection.get(random.nextInt(prevListCount)).add(prevNode);
			if (random.nextInt(8) == 0) {
				ArrayList<SdqlNode> duplicatePrevList = prevColumnNodesCollection.get(random.nextInt(prevListCount));
				if (!duplicatePrevList.contains(prevNode)) {
					duplicatePrevList.add(prevNode);
				}
			}
		}

		return prevColumnNodesCollection;

	}

	/**
	 * Straightforward reference for inverseBinarySearchCurrentNodes: per prev list,
	 * per unseen prev node, collect all contained nodes by linear scan, then sort
	 * by lower bound and remove repeated lower bounds. Relies on the generator's
	 * invariant that key lists hold distinct, disjoint lower bounds, so repeated
	 * lower bounds can only come from the same node indexed under several keys.
	 */
	private static ArrayList<ArrayList<SdqlNode>> referenceInverseBinarySearch(
			ArrayList<ArrayList<SdqlNode>> prevColumnNodesCollection,
			ArrayList<ArrayList<SdqlNode>> currentColumnNodesCollection) {

		ArrayList<ArrayList<SdqlNode>> expectedCollection = new ArrayList<>();
		Set<SdqlNode> processedNodes = new HashSet<>();

		for (ArrayList<SdqlNode> prevColumnNodes : prevColumnNodesCollection) {

			ArrayList<SdqlNode> expectedNodes = new ArrayList<>();

			for (SdqlNode prevNode : prevColumnNodes) {

				if (processedNodes.contains(prevNode)) {
					continue;
				}
				processedNodes.add(prevNode);

				ArrayList<SdqlNode> qualifyingNodes = new ArrayList<>();
				for (ArrayList<SdqlNode> currentColumnNodes : currentColumnNodesCollection) {
					for (SdqlNode candidate : currentColumnNodes) {
						if (prevNode.getLowerBound() < candidate.getLowerBound()
								&& prevNode.getUpperBound() > candidate.getUpperBound()) {
							qualifyingNodes.add(candidate);
						}
					}
				}

				if (!qualifyingNodes.isEmpty()) {
					qualifyingNodes.sort((first, second) -> Integer.compare(first.getLowerBound(), second.getLowerBound()));
					ArrayList<SdqlNode> deduplicatedNodes = new ArrayList<>();
					for (SdqlNode qualifyingNode : qualifyingNodes) {
						if (deduplicatedNodes.isEmpty() || deduplicatedNodes.get(deduplicatedNodes.size() - 1)
								.getLowerBound() != qualifyingNode.getLowerBound()) {
							deduplicatedNodes.add(qualifyingNode);
						}
					}
					expectedNodes.addAll(deduplicatedNodes);
				}
			}

			if (!expectedNodes.isEmpty()) {
				expectedCollection.add(expectedNodes);
			}
		}

		return expectedCollection;

	}

}
