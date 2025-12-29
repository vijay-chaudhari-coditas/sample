import org.modelmapper.ModelMapper;
import org.modelmapper.PropertyMap;

public class Test {
    public static int longestMonotonicSubarray(int[] nums) {
        int inLength=1, decLength=1;
        int i=0, j=0;
        int temp1=1,temp2=1;
        while(i<nums.length-1) {
            if(nums[i] < nums[i+1]) {
                i++;
                temp1++;
            } else {
                inLength = Math.max(inLength, temp1);
                temp1=1;
                i++;
            }
        }
        while(j<nums.length-1) {
            if(nums[j] > nums[j+1]) {
                j++;
                temp2++;
            } else {
                decLength = Math.max(decLength, temp2);
                temp2=1;
                j++;
            }
        }
        decLength = Math.max(decLength, temp2);
        inLength = Math.max(inLength, temp1);
        return Math.max(inLength, decLength);
    }

    static int longestUniqueSubstring(String s) {
        int[] count = new int[255];
        int l=0, result=0;
        for(int r=0; r<s.length(); r++) {
            char c = s.charAt(r);
            count[c]++;
            while(count[c]==2) {
                count[s.charAt(l)]--;
                l++;
            }
            result = Math.max(result, r-l+1);
        }
        return result;
    }

    static class ChildDto{
        String name;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }
    }

    static class TestDto {
        Long number;
        String fullName;
        ChildDto childDto;

        public Long getNumber() {
            return number;
        }

        public void setNumber(Long number) {
            this.number = number;
        }

        public String getFullName() {
            return fullName;
        }

        public void setFullName(String fullName) {
            this.fullName = fullName;
        }

        public ChildDto getChildDto() {
            return childDto;
        }

        public void setChildDto(ChildDto childDto) {
            this.childDto = childDto;
        }
    }

    public static void main(String[] args) {

        ModelMapper modelMapper = new ModelMapper();
        modelMapper.addMappings(new PropertyMap<TestDto, TestDto>() {
            @Override
            protected void configure() {
                skip(destination.getNumber());
            }
        });
        modelMapper.getConfiguration().setDeepCopyEnabled(true);

        TestDto testDto = new TestDto();
        ChildDto childDto = new ChildDto();
        childDto.setName("Child");
        System.out.println(childDto);
        testDto.setChildDto(childDto);
        testDto.setFullName("Test DTO");
        testDto.setNumber(1234L);
        System.out.println(testDto);
        TestDto newTestDto = modelMapper.map(testDto, TestDto.class);
        System.out.println(newTestDto.getChildDto());
        System.out.println(newTestDto);
    }
}
