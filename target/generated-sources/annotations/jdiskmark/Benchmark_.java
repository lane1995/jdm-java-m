package jdiskmark;

import jakarta.persistence.metamodel.SingularAttribute;
import jakarta.persistence.metamodel.StaticMetamodel;
import java.time.LocalDateTime;
import java.util.ArrayList;
import javax.annotation.Generated;
import jdiskmark.Benchmark.BlockSequence;
import jdiskmark.Benchmark.IOMode;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(Benchmark.class)
public abstract class Benchmark_ {

	public static volatile SingularAttribute<Benchmark, Double> bwAvg;
	public static volatile SingularAttribute<Benchmark, Double> bwMin;
	public static volatile SingularAttribute<Benchmark, String> os;
	public static volatile SingularAttribute<Benchmark, IOMode> ioMode;
	public static volatile SingularAttribute<Benchmark, String> partitionId;
	public static volatile SingularAttribute<Benchmark, Long> percentUsed;
	public static volatile SingularAttribute<Benchmark, BlockSequence> blockOrder;
	public static volatile SingularAttribute<Benchmark, Integer> numThreads;
	public static volatile SingularAttribute<Benchmark, Integer> blockSize;
	public static volatile SingularAttribute<Benchmark, ArrayList> samples;
	public static volatile SingularAttribute<Benchmark, String> driveModel;
	public static volatile SingularAttribute<Benchmark, Long> txSize;
	public static volatile SingularAttribute<Benchmark, Double> usedGb;
	public static volatile SingularAttribute<Benchmark, Double> totalGb;
	public static volatile SingularAttribute<Benchmark, Integer> numBlocks;
	public static volatile SingularAttribute<Benchmark, Double> bwMax;
	public static volatile SingularAttribute<Benchmark, Integer> numSamples;
	public static volatile SingularAttribute<Benchmark, Double> accAvg;
	public static volatile SingularAttribute<Benchmark, Long> iops;
	public static volatile SingularAttribute<Benchmark, String> processorName;
	public static volatile SingularAttribute<Benchmark, LocalDateTime> startTime;
	public static volatile SingularAttribute<Benchmark, Long> id;
	public static volatile SingularAttribute<Benchmark, String> arch;
	public static volatile SingularAttribute<Benchmark, LocalDateTime> endTime;

	public static final String BW_AVG = "bwAvg";
	public static final String BW_MIN = "bwMin";
	public static final String OS = "os";
	public static final String IO_MODE = "ioMode";
	public static final String PARTITION_ID = "partitionId";
	public static final String PERCENT_USED = "percentUsed";
	public static final String BLOCK_ORDER = "blockOrder";
	public static final String NUM_THREADS = "numThreads";
	public static final String BLOCK_SIZE = "blockSize";
	public static final String SAMPLES = "samples";
	public static final String DRIVE_MODEL = "driveModel";
	public static final String TX_SIZE = "txSize";
	public static final String USED_GB = "usedGb";
	public static final String TOTAL_GB = "totalGb";
	public static final String NUM_BLOCKS = "numBlocks";
	public static final String BW_MAX = "bwMax";
	public static final String NUM_SAMPLES = "numSamples";
	public static final String ACC_AVG = "accAvg";
	public static final String IOPS = "iops";
	public static final String PROCESSOR_NAME = "processorName";
	public static final String START_TIME = "startTime";
	public static final String ID = "id";
	public static final String ARCH = "arch";
	public static final String END_TIME = "endTime";

}

